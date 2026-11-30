project.description =
    "A library for handling Spring Security exceptions with customizable response formats, supporting both REST and GraphQL APIs."

dependencies {
    compileOnly(platform("org.springframework.security:spring-security-bom:7.2.0"))

    compileOnly("org.springframework.security:spring-security-core")
    compileOnly("org.springframework.security:spring-security-web")

    compileOnly("jakarta.servlet:jakarta.servlet-api:6.1.0")

    testImplementation("org.springframework.security:spring-security-core")
    testImplementation("org.springframework.security:spring-security-web")
    testImplementation("jakarta.servlet:jakarta.servlet-api:6.1.0")
    testImplementation("org.mockito:mockito-junit-jupiter:5.25.0")
}
