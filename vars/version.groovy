def call(String bumpType = 'minor') {
    dir('app') {
        echo 'bumping version....'
        def jsonFile1 = readJSON file: 'package.json'
        echo "Version from file: ${jsonFile1.version}"
        sh "npm version ${bumpType} --no-git-tag-version"
        def jsonFile2 = readJSON file: 'package.json'
        echo "Version from file: ${jsonFile2.version}"
        env.BUILD_VERSION = "${jsonFile2.version}"
        }
}