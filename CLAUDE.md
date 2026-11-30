# CLAUDE.md

A servlet filter that turns Spring Security `AuthenticationException` and `AccessDeniedException` into JSON responses for REST and GraphQL endpoints, chosen by URL pattern. README.md describes the handlers, the properties and the public API; read it before changing either.

## Modules

- `spring-security-exception-handler`: the filter, the `SpringSecurityExceptionHandler` interface, its builder and the ready-made predicate, response writer and exception mappings in `handler/functions`.
- `spring-security-exception-handler-starter`: the Spring Boot auto-configuration that builds the `default` and `graphql` handlers from `dev.clutcher.security` properties, and the `AbstractHttpConfigurer` registered in `spring.factories` that adds the filter after `ExceptionTranslationFilter`.

## Build

```bash
./gradlew build
```

Gradle runs on any current JDK; the toolchain compiles to Java 17, the minimum for consumers, so keep the code to Java 17 language features.

## Release

Release with the `release` skill in `.claude/skills/release`, which bumps the version, dry-runs JReleaser and then deploys to Maven Central and GitHub. JReleaser reads every credential from `~/.jreleaser/config.properties` and signs with the local `gpg` key, so keep credentials out of `build.gradle.kts` and never read the values of that file.

## Commits

Conventional commits (`feat:`, `fix:`, `refactor:`, `test:`, `docs:`, `build:`): the release changelog is generated from them.
