pipeline {
    agent any

    stages {
        stage('Checkout Source Code') {
            steps {
                echo "--- Pulling code from branch: ${params.BRANCH} ---"
                checkout([$class: 'GitSCM',
                    branches: [[name: "${params.BRANCH}"]],
                    userRemoteConfigs: [[
                        url: 'https://bitbucket.org/lizai/uplizd-ui-miniapp-auto-testing.git',
                        credentialsId: 'bitbucket-repo-token-uplizd-miniapps'
                    ]]
                ])
            }
        }

        stage('Execute Automation Test') {
            steps {
                script {

                    echo "--- Running test in project: ${params.TEST_FOLDER} ---"


                    if (params.SUITE_XML == null || params.SUITE_XML.trim() == '') {
                        error 'Test suite XML path is required. Please provide a valid path.'
                    }

                    dir("${params.TEST_FOLDER}") {

                        sh "mvn clean test -DsuiteXmlFile='${params.SUITE_XML}' -Denv=${params.ENV} -Dheadless=${params.HEADLESS} -DSLOW_MO_MS=${params.SLOW_MO_MS} -DtestFolder=${params.TEST_FOLDER}"
                    }
                }
            }
        }
    }

    post {
        failure {
            script {

                echo "--- Archiving failed test screenshots and surefire reports ---"
                archiveArtifacts artifacts: "${params.TEST_FOLDER}/**/*.png, ${params.TEST_FOLDER}/target/surefire-reports/**/*", allowEmptyArchive: true

                def shouldNotify = (params.NOTIFY == null || params.NOTIFY == true || params.NOTIFY.toString().toLowerCase() == 'true')

                if (shouldNotify) {
                    def failedMethods = sh(
                        script: """
                            if [ -f ${params.TEST_FOLDER}/target/surefire-reports/testng-results.xml ]; then
                                FAILED=\$(grep 'status="FAIL"' ${params.TEST_FOLDER}/target/surefire-reports/testng-results.xml || true)
                                if [ -n "\$FAILED" ]; then
                                    echo "\$FAILED" | sed 's/.*name="\\([^"]*\\)".*/\\1/' | sort | uniq | tr '\\n' ',' | sed 's/,\$//'
                                else
                                    echo "N/A (No failed methods found in XML)"
                                fi
                            else
                                echo "N/A (No report found)"
                            fi
                        """,
                        returnStdout: true
                    ).trim()

                    failedMethods = failedMethods.replaceAll('"', "'").replaceAll('\n', ' ')

                    withCredentials([string(credentialsId: 'SLACK_WEBHOOK_URL', variable: 'SECRET_WEBHOOK')]) {
                        sh """
                            curl -X POST -H 'Content-type: application/json' \
                            --data '{"text":"❌ *AUTOMATION TEST FAILED*\\n*Failed Tests:* ${failedMethods}\\n*Suite:* ${params.SUITE_XML}\\n*Branch:* ${params.BRANCH}\\n*Environment:* ${params.ENV}\\n*Build Details:* ${env.BUILD_URL}"}' \
                            \$SECRET_WEBHOOK
                        """
                    }
                } else {
                    echo "--- NOTIFY param is false. Skipping Slack notification. ---"
                }
            }
        }
    }
}