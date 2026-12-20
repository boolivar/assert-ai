plugins {
    id("java-library-conventions")
}

description = "assert-ai OpenAI provider"

dependencies {
    api(project(":assert-ai-core"))
    api(libs.openai.java)
    testImplementation(libs.bundles.testcontainers)
}
