String devBranch = "develop"

pipeline {
    agent any 
    // tools {
    //     nodejs 'Node 22'  // Reference the Node.js version configured in Jenkins Global Tool Configuration
    // }
    stages {
        stage('Build') { 
            steps {
              // git branch: "${devBranch}", credentialsId: 'github', url: 'git@github.com:Yatnavat/rjaa-ui-apps.git' ${serviceDevProfile}
              // Clone the repository using credentials
                git url: 'https://github.com/suyog-patil1996/Sample-Testing-Repository.git',
                    credentialsId: '1f18a8ef-8d97-4349-a7d3-20d603faaa22'
                  //  nodejs(nodeJSInstallationName: 'node22.13.1') {
                        sh "/bin/bash /var/jenkins_home/workspace/Project/Sample-Testing-Repository/build.sh"
                   / }
            }
        }
      
       
        stage('Deploy Dev') { 
            steps {
                script {
                    // Start the Angular development server (this will bind to localhost:4200)
                   // echo 'Starting Angular development server on localhost:4200...'
                    sh 'ng serve --port 4200 & disown'
                    }
                }
            }
        }
    }
