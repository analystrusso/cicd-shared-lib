def call(String remoteUrl = 'https://x-access-token:$GH_TOKEN@github.com/analystrusso/jenkins-pipeline-exercise.git') {
    echo 'commit version update'
    withCredentials([string(credentialsId: 'github-PAT', variable: 'GH_TOKEN')]) {
        sh 'git config --global user.email "jenkins@example.com"'
        sh 'git config --global user.name "jenkins"'
        sh "git remote set-url origin ${remoteUrl}"
        sh 'git add .'
        sh 'git commit -m "ci: version bump"'
        sh 'git push origin HEAD:dev'
    }
}