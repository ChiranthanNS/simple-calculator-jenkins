pipeline {
    agent any

    // Configure these exact names under Manage Jenkins > Tools.
    tools {
        jdk 'JDK 25'
        maven 'Maven-3.10'
    }

    environment {
        DOCKER_REPO = 'dradityacr/calculator-jenkins'
    }

    options {
        timestamps()
        disableConcurrentBuilds()
    }

    stages {
        stage('SCM Synchronization') {
            steps {
                echo 'Pulling the latest code from GitHub...'
                checkout scm
            }
        }

        stage('Static Verification') {
            steps {
                echo 'Validating the Maven project...'
                bat 'mvn -B validate'
            }
        }

        stage('Compilation & Automated Testing') {
            steps {
                echo 'Compiling the calculator and running JUnit tests...'
                bat 'mvn -B clean package'
            }
            post {
                always {
                    junit testResults: '**/target/surefire-reports/*.xml', allowEmptyResults: false
                }
            }
        }

        stage('Docker Image Build') {
            steps {
                echo 'Building the Docker image...'
                bat 'docker build -t %DOCKER_REPO%:%BUILD_NUMBER% .'
            }
        }

        stage('Docker Image Tag') {
            steps {
                echo 'Tagging the image as latest...'
                bat 'docker tag %DOCKER_REPO%:%BUILD_NUMBER% %DOCKER_REPO%:latest'
            }
        }

        stage('Docker Hub Credential Verification') {
            steps {
                withCredentials([
                    usernamePassword(
                        credentialsId: 'dockerhub-credentials',
                        usernameVariable: 'DOCKER_USERNAME',
                        passwordVariable: 'DOCKER_PASSWORD'
                    )
                ]) {
                    bat '''
                        @echo off
                        echo Verifying Docker Hub credentials...
                        powershell.exe -NoLogo -NoProfile -NonInteractive -ExecutionPolicy Bypass -Command "$env:DOCKER_PASSWORD | docker login --username $env:DOCKER_USERNAME --password-stdin; exit $LASTEXITCODE"
                        if errorlevel 1 (
                            echo Docker Hub authentication failed.
                            exit /b 1
                        )
                        echo Docker Hub authentication successful.
                        docker logout
                    '''
                }
            }
        }

        stage('Push to Docker Hub') {
            steps {
                withCredentials([
                    usernamePassword(
                        credentialsId: 'dockerhub-credentials',
                        usernameVariable: 'DOCKER_USERNAME',
                        passwordVariable: 'DOCKER_PASSWORD'
                    )
                ]) {
                    bat '''
                        @echo off
                        echo Logging in to Docker Hub...
                        powershell.exe -NoLogo -NoProfile -NonInteractive -ExecutionPolicy Bypass -Command "$env:DOCKER_PASSWORD | docker login --username $env:DOCKER_USERNAME --password-stdin; exit $LASTEXITCODE"
                        if errorlevel 1 exit /b 1

                        echo Pushing build-number image...
                        docker push %DOCKER_REPO%:%BUILD_NUMBER%
                        if errorlevel 1 (
                            docker logout
                            exit /b 1
                        )

                        echo Pushing latest image...
                        docker push %DOCKER_REPO%:latest
                        if errorlevel 1 (
                            docker logout
                            exit /b 1
                        )

                        echo Both Docker images were pushed successfully.
                        docker logout
                    '''
                }
            }
        }
    }

    post {
        success {
            echo 'Jenkins build, tests, and Docker deployment completed successfully.'
        }
        failure {
            echo 'Pipeline failed. Check the Jenkins Console Output.'
        }
        always {
            echo 'Pipeline execution finished.'
        }
    }
}
