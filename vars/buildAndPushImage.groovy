def call(Map config = [:]) {

    // Validate inputs
    if (!config.imageName) {
        error "imageName is required"
    }

    if (!config.tag) {
        error "tag is required"
    }

    if (!config.credentialsId) {
        error "credentialsId is required"
    }

    def image = "${config.imageName}:${config.tag}"

    echo "Building Docker image: ${image}"

    // Build Docker image
    sh "docker build -t ${image} ."

    // Login and push image
    docker.withRegistry(
        '',
        config.credentialsId
    ) {
        def dockerImage = docker.image(image)
        dockerImage.push()
    }

    echo "Successfully pushed ${image}"
}
