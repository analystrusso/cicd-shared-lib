def call() {
    dir('app') {
        echo 'testing the app....'
        sh 'npm test'
    }
}