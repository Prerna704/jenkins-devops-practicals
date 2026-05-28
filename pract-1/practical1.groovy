
pipeline {
    agent any

    stages {

        stage('Create Folder') {
            steps {
                bat 'mkdir Folder1Jenkins'
            }
        }

        stage('Create File') {
            steps {
                bat 'type nul > Folder1Jenkins\\myFile.txt'
            }
        }
    }
}

