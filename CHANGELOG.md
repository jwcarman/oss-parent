# Changelog

All notable changes to this project are documented in this file. The format is based on
[Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and this project adheres to
[Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

## [1.0.0] - 2026-12-16

### Added

- The shared parent POM, extracted from Bulla's: pinned plugin versions, `-Xlint:all -Werror`,
  Spotless, the `ci` profile (JaCoCo, dependency analysis, enforcer, license headers), the
  `release` profile (sources, javadoc, CycloneDX SBOM, GPG, Central publishing) and PIT with
  incremental history at a fixed, version-independent path.
- `java.release`: the Java release a library compiles for, required.
- Integration tests for single-module and multi-module libraries.

[Unreleased]: https://github.com/jwcarman/oss-parent/compare/1.0.0...HEAD
[1.0.0]: https://github.com/jwcarman/oss-parent/releases/tag/1.0.0
