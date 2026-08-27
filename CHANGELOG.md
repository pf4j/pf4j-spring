## Change Log
All notable changes to this project will be documented in this file.
This project adheres to [Semantic Versioning](http://semver.org/).

### [Unreleased][unreleased]

#### Fixed
- Compile with `-proc:full`. Since JDK 23 javac no longer runs annotation processors found on
  the classpath, so the PF4J processor stopped generating `META-INF/extensions.idx` and no
  extension was discovered at runtime (see pf4j#614)

#### Changed
- Upgrade to Spring Framework 7.0.9 (Java 17 baseline, Jakarta EE 11)
- Upgrade to PF4J 3.15.1. Since PF4J 3.15.0 every `org.pf4j.*` class is delegated to the
  parent class loader, so the demo now supplies its own `PluginClassLoader`. Applications
  whose plugins live outside the `org.pf4j` package are not impacted.
- Manage the Spring versions through `spring-framework-bom`
- Compile with `-parameters`, required since Spring Framework 6.1
- The library now depends on `slf4j-api` only, the SLF4J binding is up to the application
- Build and verify on JDK 17, 21 and 25

#### Added
- Unit and integration tests for `SpringExtensionFactory`, `SingletonSpringExtensionFactory`
  and `SpringPluginManager`

#### Removed
- The `jdk9-build` profile and its `javax.annotation-api` dependency, superseded by
  `jakarta.annotation-api`
- The unused `commons-lang` dependency of the `pf4j-spring` module

### [0.10.0] - 2025-05-24

#### Changed
- [#89]: Upgrade dependencies (PF4J 3.13.0 and Spring Framework 6.2.2)

### [0.9.0] - 2024-05-10

#### Fixed
- [#58]: SpringPlugin start/stop/start results in Exception

[unreleased]: https://github.com/decebals/pf4j-spring/compare/release-0.10.0...HEAD
[0.10.0]: https://github.com/decebals/pf4j-spring/compare/release-0.9.0...release-0.10.0
[0.9.0]: https://github.com/decebals/pf4j-spring/compare/release-0.8.0...release-0.9.0

[#89]: https://github.com/pf4j/pf4j-spring/pull/89
[#58]: https://github.com/pf4j/pf4j-spring/issues/58
