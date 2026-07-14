package handlers.email;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.microsoft.playwright.Page;
import core.constants.TimeoutConstants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.SkipException;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.time.Instant;
import java.util.Comparator;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class MaildropHandler {

    private static final Logger LOGGER = LoggerFactory.getLogger(MaildropHandler.class);

    private static final String MAILDROP_API_URL = "https://api.maildrop.cc/graphql";
    private static final String RESET_PASSWORD_SUBJECT = "Reset your password";
    private static final String INBOX_QUERY =
            "query Inbox { inbox(mailbox:\"%s\") { id subject date headerfrom } }";
    private static final String MESSAGE_QUERY =
            "query Message { message(mailbox:\"%s\", id:\"%s\") { id subject date data html } }";
    private static final Pattern PASSWORD_RESET_CODE_PATTERN =
            Pattern.compile("(?is)Your\\s+Password\\s+Reset\\s+Code\\D{0,80}(\\d{6})");
    private static final Pattern ENTER_OTP_CODE_PATTERN =
            Pattern.compile("(?is)Enter\\s+the\\s+OTP\\s+code\\D{0,80}(\\d{6})");
    private static final Duration MAILDROP_POLL_INTERVAL = Duration.ofSeconds(10);
    private static final Duration MESSAGE_TIME_TOLERANCE = Duration.ofSeconds(5);
    private static final HttpClient HTTP_CLIENT = HttpClient.newHttpClient();

    private MaildropHandler() {
    }

    public static String fetchOtpFromMaildrop(Page mainPage, String emailAddress) {
        return fetchOtpFromMaildrop(mainPage, emailAddress, null);
    }

    public static String fetchOtpFromMaildrop(Page mainPage, String emailAddress, Instant requestedAfter) {
        LOGGER.info("[ACTION] Fetch forgot password OTP from Maildrop for email: {}", emailAddress);
        String mailboxName = getMailboxName(emailAddress);
        Instant deadline = Instant.now().plusMillis(TimeoutConstants.LONG_TIMEOUT);

        while (Instant.now().isBefore(deadline)) {
            Optional<MaildropMessage> latestMessage = findLatestResetPasswordMessage(mailboxName, requestedAfter);
            if (latestMessage.isPresent()) {
                String otp = fetchOtpFromMessage(mailboxName, latestMessage.get());
                LOGGER.info("[ACTION] Fetch forgot password OTP from Maildrop completed");
                return otp;
            }
            waitBeforeNextPoll();
        }

        throw new SkipException("Reset password email not found in Maildrop inbox.");
    }

    private static String getMailboxName(String emailAddress) {
        if (emailAddress == null || !emailAddress.contains("@")) {
            throw new IllegalArgumentException("Maildrop email must include mailbox and domain.");
        }
        return emailAddress.split("@")[0];
    }

    private static Optional<MaildropMessage> findLatestResetPasswordMessage(String mailboxName, Instant requestedAfter) {
        LOGGER.info("[ACTION] Find latest Maildrop reset password email for mailbox: {}", mailboxName);
        JsonArray inbox = executeGraphQl(String.format(INBOX_QUERY, mailboxName))
                .getAsJsonObject("data")
                .getAsJsonArray("inbox");

        return inbox.asList().stream()
                .map(JsonElement::getAsJsonObject)
                .filter(message -> RESET_PASSWORD_SUBJECT.equals(getString(message, "subject")))
                .map(MaildropHandler::toMaildropMessage)
                .filter(message -> isMessageAfterRequest(message, requestedAfter))
                .max(Comparator.comparing(MaildropMessage::date));
    }

    private static boolean isMessageAfterRequest(MaildropMessage message, Instant requestedAfter) {
        if (requestedAfter == null) {
            return true;
        }
        Instant acceptedAfter = requestedAfter.minus(MESSAGE_TIME_TOLERANCE);
        return !message.date().isBefore(acceptedAfter);
    }

    private static MaildropMessage toMaildropMessage(JsonObject message) {
        return new MaildropMessage(
                getString(message, "id"),
                getString(message, "subject"),
                Instant.parse(getString(message, "date"))
        );
    }

    private static String fetchOtpFromMessage(String mailboxName, MaildropMessage message) {
        LOGGER.info("[ACTION] Read OTP code from Maildrop message id: {}", message.id());
        JsonObject messageBody = executeGraphQl(String.format(MESSAGE_QUERY, mailboxName, message.id()))
                .getAsJsonObject("data")
                .getAsJsonObject("message");

        String emailContent = normalizeEmailContent(messageBody);
        Optional<String> otp = findOtpCode(emailContent);
        if (otp.isEmpty()) {
            LOGGER.warn("[ACTION] OTP code was not found in Maildrop message id: {}", message.id());
            throw new SkipException("OTP code not found in Maildrop email.");
        }

        LOGGER.info("[ACTION] Read OTP code from Maildrop message completed");
        return otp.get();
    }

    private static String normalizeEmailContent(JsonObject messageBody) {
        String data = getString(messageBody, "data");
        String html = getString(messageBody, "html")
                .replaceAll("(?is)<style.*?</style>", " ")
                .replaceAll("(?is)<[^>]+>", " ");
        return (data + "\n" + html).replaceAll("\\s+", " ");
    }

    private static Optional<String> findOtpCode(String emailContent) {
        Optional<String> passwordResetCode = findFirstMatch(PASSWORD_RESET_CODE_PATTERN, emailContent);
        if (passwordResetCode.isPresent()) {
            return passwordResetCode;
        }
        return findFirstMatch(ENTER_OTP_CODE_PATTERN, emailContent);
    }

    private static Optional<String> findFirstMatch(Pattern pattern, String value) {
        Matcher matcher = pattern.matcher(value);
        if (matcher.find()) {
            return Optional.of(matcher.group(1));
        }
        return Optional.empty();
    }

    private static JsonObject executeGraphQl(String query) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(MAILDROP_API_URL))
                .timeout(Duration.ofMillis(TimeoutConstants.LONG_TIMEOUT))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(toGraphQlBody(query)))
                .build();

        try {
            HttpResponse<String> response = HTTP_CLIENT.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() >= 400) {
                throw new SkipException("Maildrop API returned status: " + response.statusCode());
            }
            JsonObject body = JsonParser.parseString(response.body()).getAsJsonObject();
            if (body.has("errors")) {
                throw new SkipException("Maildrop API returned errors: " + body.get("errors"));
            }
            return body;
        } catch (IOException exception) {
            throw new SkipException("Unable to call Maildrop API.", exception);
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new SkipException("Interrupted while calling Maildrop API.", exception);
        }
    }

    private static String toGraphQlBody(String query) {
        return "{\"query\":\"" + query.replace("\\", "\\\\").replace("\"", "\\\"") + "\"}";
    }

    private static String getString(JsonObject jsonObject, String key) {
        JsonElement value = jsonObject.get(key);
        return value == null || value.isJsonNull() ? "" : value.getAsString();
    }

    private static void waitBeforeNextPoll() {
        LOGGER.info("[ACTION] Reset password email not ready yet, wait before polling Maildrop again");
        try {
            Thread.sleep(MAILDROP_POLL_INTERVAL.toMillis());
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new SkipException("Interrupted while waiting for Maildrop email.", exception);
        }
    }

    private record MaildropMessage(String id, String subject, Instant date) {
    }
}
