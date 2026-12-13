
pipeline {
    agent any

    environment {
        SCHOOL_NAME = 'Cedar Valley Academy'
    }

    stages {

        stage('Welcome') {
            steps {
                echo "Welcome to ${SCHOOL_NAME}"
            }
        }

        stage('Checkout') {
            steps {
                echo 'Checking source code'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Starting website build'

                bat 'dir'

                bat '''
                    if not exist index.html (
                        echo ERROR: Homepage not found
                        exit /b 1
                    )
                    echo Homepage found successfully
                '''
            }
        }

        stage('Test') {
            steps {
                echo 'Running website validation'
                bat 'if exist index.html (echo TEST PASSED) else (exit /b 1)'
            }
        }

        stage('Deploy') {
            steps {
                echo 'Deployment stage ready'
                echo 'Docker deployment will be added later'
            }
        }
    }

    post {
        success {
            echo 'CEDAR VALLEY BUILD SUCCESSFUL'
        }

        failure {
            echo 'CEDAR VALLEY BUILD FAILED'
        }

        always {
            echo 'Pipeline execution finished'
        }
    }
}
