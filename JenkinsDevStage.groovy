String devBranch = "develop"
String stageBranch = "master"

String serviceDevProfile = "development"
String serviceStageProfile = "staging"

pipeline {
    agent any
  tools {
        nodejs 'Node 22'  // Reference the Node.js version configured in Jenkins Global Tool Configuration
       }
    parameters {
        choice(name: 'Environment', choices: 'DEV\nSTAGE', description: 'Environment to deploy')
        string(name: 'Branch', defaultValue: '', description: 'Any specific Git branch to deploy?\nDefault branches : DEV (develop), STAGE (master)')
    }
    
    stages {
        stage('Build Dev'){
            when {
                expression { 
                   return params.Environment == 'DEV'
                }
            }
            
            steps {
                script {
                    echo "Builing for environment : ${params.Environment}"

                   
                    if(params.Branch != ""){
                        devBranch = params.Branch
                    }
                    echo "Builing branch : ${devBranch}"

                    git branch: "${devBranch}", credentialsId: '1f18a8ef-8d97-4349-a7d3-20d603faaa22', 
                    url: 'https://github.com/suyog-patil1996/Sample-Testing-Repository.git'
                    // nodejs(nodeJSInstallationName: 'node22.13.0') {
                    //     sh "/var/jenkins_home/workspace/Sample-Testing-Repository/UI-Sample-Parameter/Deployment/JenkinsDevStage.sh ${serviceDevProfile}"
                    // }
                }
            }
        }
        stage('Deploy Dev'){
            when {
                expression { 
                   return params.Environment == 'DEV'
                }
            }
            steps {
                script {
                    echo "Deploying for environment : ${params.Environment}"
                    sh 'ng serve --host 0.0.0.0 --port 4200'
                    }
                }
            }
        stage('Build Stage'){
            when {
                expression { 
                   return params.Environment == 'STAGE'
                }
            }
            steps {
                script {
                    echo "Builing for environment : ${params.Environment}"
                   
                    if(params.Branch != ""){
                        stageBranch = params.Branch
                    }
                    echo "Builing branch : ${stageBranch}"
                    git branch: "${stageBranch}", credentialsId: '1f18a8ef-8d97-4349-a7d3-20d603faaa22', 
                   url: 'https://github.com/suyog-patil1996/Sample-Testing-Repository.git'
                    // nodejs(nodeJSInstallationName: 'node22.13.0') {
                    //     sh "/var/jenkins_home/workspace/Sample-Testing-Repository/UI-Sample-Parameter/Deployment/JenkinsDevStage.sh ${serviceDevProfile}"
                    // }
                }
            }
        }
        stage('Deploy Stage'){
            when {
                expression { 
                   return params.Environment == 'STAGE'
                }
            }
            steps {
                script {
                    echo "Deploying for environment : ${params.Environment}"
                    sh 'ng serve --host 0.0.0.0 --port 4200'
                    }
                }
            }
        }
    }