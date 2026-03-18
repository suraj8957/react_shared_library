def debug() {
    sh '''
    pwd
    ls -la
    '''
}

def checkVersion() {
    sh 'trivy --version'
}

def runScan() {
    sh 'trivy fs .'
}

def severityScan(severity = "HIGH,CRITICAL") {
    sh "trivy fs --severity ${severity} ."
}

def generateReport() {
    sh '''
    curl -o html.tpl https://raw.githubusercontent.com/aquasecurity/trivy/main/contrib/html.tpl
    trivy fs --format template --template "@html.tpl" -o trivy-report.html .
    '''
}

def publishReport() {
    publishHTML(target: [
        reportDir: '.',
        reportFiles: 'trivy-report.html',
        reportName: 'Trivy Report',
        allowMissing: false,
        alwaysLinkToLastBuild: true,
        keepAll: true
    ])
}