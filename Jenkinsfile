pipeline {
    agent any 
    tools {
        nodejs 'Node 22'  // Reference the Node.js version configured in Jenkins Global Tool Configuration
    }
    stages {
        
        stage('Install Angular CLI') {
            steps {
                sh 'npm install -g @angular/cli'
                sh 'npm install'
            }
        }
      
        stage('Serve on localhost:4200') { 
            steps {
                script {
                    // Start the Angular development server (this will bind to localhost:4200)
                    echo 'Starting Angular development server on localhost:4200...'
                    sh 'ng serve --host 0.0.0.0 --port 4200'
                }
            }
        }
    }
}
