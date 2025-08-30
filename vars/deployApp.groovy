def call(String warFile, String appName, String tomcatUrl, String credsId) {
    echo "Deploying ${warFile} to Tomcat as ${appName}"

    withCredentials([usernamePassword(credentialsId: credsId, usernameVariable: 'USER', passwordVariable: 'PASS')]) {
        sh """
        curl -u $USER:$PASS \
        "${tomcatUrl}/manager/text/deploy?path=/${appName}&update=true" \
        --upload-file ${warFile}
        """
    }
}
