def call(String buildImage = 'analystrusso/jenkins-exercise') {
    echo 'building the app...'
    echo 'pushing the app...'
    withCredentials([usernamePassword(credentialsId: 'dockerhub-creds', usernameVariable: 'USER', passwordVariable: 'PASS')]){
        sh "docker build -t ${buildImage}:${BUILD_VERSION} ."
        sh 'echo $PASS | docker login -u $USER --password-stdin'
        sh "docker push ${buildImage}:${BUILD_VERSION}"
    }
}