# Changelog

All notable changes to this project are documented in this file. The format is based on
[Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and this project adheres to
[Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

## [1.3.0] - 2026-12-29

### Changed

- PIT 1.31.1 and Arcmutate 1.8.0.
- Source plugin 3.5.0 and enforcer plugin 3.8.0.

## [1.2.0] - 2026-12-17

### Changed

- Mutation testing uses [Arcmutate](https://www.arcmutate.com) in place of PIT's own history
  plugin. History is now a text file, `~/.pitest-history/<groupId>/<artifactId>.txt`; an old `.bin`
  history is ignored, so the first run after upgrading is a full one. A library needs
  `arcmutate-licence.txt` at its git root, or PIT fails with "No licence found".

### Added

- The license header check skips `.claude/`, `.worktrees/` and `specs/` at the repository root:
  agent settings and hooks, git worktrees, and Ralph's specs.
- Arcmutate's git plugin: `-DextraFeatures='+GIT(from[origin/main])'` mutates only the code a branch
  changed, and the shared mutation workflow uses it to annotate pull requests.
- `com.arcmutate:pitest-github-maven-plugin` in plugin management, so the workflow's PR report
  runs a known version.

## [1.1.0] - 2026-12-17

### Fixed

- The license header check skips `src/main/resources` and `src/test/resources` in every module,
  including modules the default build doesn't include (ones listed only in a profile), which the
  root module checks itself.
- The PIT comment named a `pitest` profile that doesn't exist.

### Changed

- Surefire and failsafe 3.7.0. A library with Jazzer fuzz tests keeps them below 3.6.0 (Jazzer
  0.30.0 implements the old `ArgumentsProvider` SPI) by setting `surefire.plugin.version` and
  `failsafe.plugin.version` to 3.5.6.

## [1.0.0] - 2026-12-16

### Added

- The shared parent POM, extracted from Bulla's: pinned plugin versions, `-Xlint:all -Werror`,
  Spotless, the `ci` profile (JaCoCo, dependency analysis, enforcer, license headers), the
  `release` profile (sources, javadoc, CycloneDX SBOM, GPG, Central publishing) and PIT with
  incremental history at a fixed, version-independent path.
- `java.release`: the Java release a library compiles for, required.
- Integration tests for single-module and multi-module libraries.

[Unreleased]: https://github.com/jwcarman/oss-parent/compare/1.3.0...HEAD
[1.3.0]: https://github.com/jwcarman/oss-parent/releases/tag/1.3.0
[1.2.0]: https://github.com/jwcarman/oss-parent/releases/tag/1.2.0
[1.1.0]: https://github.com/jwcarman/oss-parent/releases/tag/1.1.0
[1.0.0]: https://github.com/jwcarman/oss-parent/releases/tag/1.0.0
