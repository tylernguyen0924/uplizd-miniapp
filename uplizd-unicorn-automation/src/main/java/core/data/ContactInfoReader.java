package core.data;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;

public final class ContactInfoReader {

    private static final String CONTACT_JSON_PATH = "contact.json";
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private ContactInfoReader() {
    }

    public static ContactInfo load() {
        try (InputStream inputStream = ContactInfoReader.class.getClassLoader().getResourceAsStream(CONTACT_JSON_PATH)) {
            if (inputStream == null) {
                throw new IllegalStateException("Missing resource: " + CONTACT_JSON_PATH);
            }
            return OBJECT_MAPPER.readValue(inputStream, ContactInfo.class);
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to read resource: " + CONTACT_JSON_PATH, exception);
        }
    }
}
