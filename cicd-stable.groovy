node('linux') {
  stage ('Poll') {
    checkout([
      $class: 'GitSCM', branches: [[name: '*/main']], extensions: [],
      userRemoteConfigs: [[url: 'https://github.com/zopencommunity/libxcbport.git']]])
  }
  stage('Build') {
    build job: 'Port-Pipeline', parameters: [
      string(name: 'PORT_GITHUB_REPO', value: 'https://github.com/zopencommunity/libxcbport.git'),
      string(name: 'PORT_DESCRIPTION', value: 'X.Org: C-language binding for the X Window System'),
      string(name: 'BUILD_LINE', value: 'STABLE')
    ]
  }
}
