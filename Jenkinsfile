pipeline {
    agent any

    parameters {
        choice(
            name: 'TEST_SUITE',
            choices: ['smoke', 'regression', 'all'],
            description: 'Select test suite'
        )
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Run Tests') {
            steps {
                script {
                    if (params.TEST_SUITE == 'smoke') {
                        bat '.\\gradlew test -Dcucumber.filter.tags="@smoke"'
                    } else if (params.TEST_SUITE == 'regression') {
                        bat '.\\gradlew test -Dcucumber.filter.tags="@regression"'
                    } else {
                        bat '.\\gradlew test'
                    }
                }
            }
        }

        stage('Publish Report') {
            steps {
                publishHTML([
                    reportDir: 'target',
                    reportFiles: 'extent-report.html',
                    reportName: 'Extent Report'
                ])
            }
        }
    }
}