
pipeline {

    agent any

    stages {

        stage('Check Docker') {
            steps {
                bat 'docker --version'
            }
        }

        stage('Pull Docker Image') {
            steps {
                bat 'docker pull nginx'
            }
        }

        stage('Run Container') {
            steps {
                bat 'docker run -d -p 8085:80 --name my-nginx nginx'
            }
        }
    }
}
