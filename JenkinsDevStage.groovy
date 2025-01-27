pipeline {
    agent any
    tools {
        nodejs 'Node 22'  // Node.js version configured in Jenkins Global Tool Configuration
    }
    parameters {
        choice(
            name: 'Environment',
            choices: ['DEV', 'STAGE'],
            description: 'Select the environment to deploy (DEV for develop, STAGE for master branch)'
        )
        string(
            name: 'Branch',
            defaultValue: '',
            description: 'Specify a Git branch to deploy (default: DEV=develop, STAGE=master)'
        )
    }
    stages {
        stage('Build') {
            when {
                anyOf {
                    expression { params.Environment == 'DEV' }
                    expression { params.Environment == 'STAGE' }
                }
            }
            steps {
                script {
                    def branchToBuild = (params.Environment == 'DEV') ? 'develop' : 'master'
                    if (params.Branch?.trim()) {
                        branchToBuild = params.Branch
                    }
                    echo "Building for environment: ${params.Environment}"
                    echo "Using branch: ${branchToBuild}"
                    
                    git branch: branchToBuild, 
                        credentialsId: '1f18a8ef-8d97-4349-a7d3-20d603faaa22', 
                        url: 'https://github.com/suyog-patil1996/Sample-Testing-Repository.git'
                }
            }
        }
        stage('Deploy Dev') {
            when {
                
                    expression { params.Environment == 'DEV' }
                   
                
            }
            steps {
                script {
                    echo "Deploying for environment: ${params.Environment}"
                    sh 'nohup ng serve --host 0.0.0.0 --port 4200 &'
                                }
            }
        }
        stage('Deploy Stage') {
            when {
                
                    expression { params.Environment == 'STAGE' }
                   
                
            }
            steps {
                script {
                    echo "Deploying for environment: ${params.Environment}"
                    sh 'nohup ng serve --host 0.0.0.0 --port 4200 &'
                                }
            }
        }
    }
}
