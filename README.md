# oss-parent

[![CI](https://github.com/jwcarman/oss-parent/actions/workflows/maven.yml/badge.svg)](https://github.com/jwcarman/oss-parent/actions/workflows/maven.yml)
[![Maven Central](https://img.shields.io/maven-central/v/org.jwcarman/oss-parent)](https://central.sonatype.com/artifact/org.jwcarman/oss-parent)
[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](https://opensource.org/licenses/Apache-2.0)

The shared parent POM of James Carman's open-source Java libraries. It is one layer of the
[repo standard](https://github.com/jwcarman/.github/blob/main/STANDARD.md): plugin versions, the
build's checks and the release setup live here once instead of in every library.

```xml
<parent>
    <groupId>org.jwcarman</groupId>
    <artifactId>oss-parent</artifactId>
    <version>1.2.0</version>
</parent>

<properties>
    <java.release>25</java.release>
</properties>
```

A library sets `java.release` (the build stops without it) and its own `url` and `scm`.

## What it gives a library

| | |
|---|---|
| Every build | `-Xlint:all -Werror`, Spotless (google-java-format) check, failsafe for `*IT` tests, pinned versions of every plugin |
| `-Pci` | JaCoCo coverage, `dependency:analyze` (fails on warnings), enforcer dependency hygiene, license header check |
| `-Prelease` | sources, javadoc, CycloneDX SBOM, GPG signatures, Central publishing (used by the shared publish workflow) |
| `pitest-maven` | PIT with STRONGER mutators and [Arcmutate](https://www.arcmutate.com): incremental history in `~/.pitest-history/<groupId>/<artifactId>.txt`, and `+GIT` to mutate only changed code |

```bash
./mvnw -Pci verify                    # what CI runs
./mvnw spotless:apply                 # format
./mvnw license:format                 # add license headers
./mvnw test-compile org.pitest:pitest-maven:mutationCoverage   # mutation testing
./mvnw test-compile org.pitest:pitest-maven:mutationCoverage -DextraFeatures='+GIT(from[origin/main])'   # only what this branch changed
```

Arcmutate needs its licence, `arcmutate-licence.txt`, at the root of the library's git repo; without
it every PIT run fails with "No licence found". The licence covers packages under `org.jwcarman`,
and `oss-sync` keeps a copy in every library.

A library on `spring-boot-starter-parent` switches to this parent and imports
`org.springframework.boot:spring-boot-dependencies` as a BOM in `dependencyManagement`.

## Testing this parent

`./mvnw -Prun-its verify` builds each project under `src/it` against it: a single-module and a
multi-module library through `-Pci,release`, a library that forgot `java.release`, and two PIT
runs that must reuse history.

## Acknowledgements

Mutation testing runs on [PIT](https://pitest.org) with [Arcmutate](https://www.arcmutate.com),
which reports surviving mutants on every pull request. Arcmutate provides oss-parent's licence free
of charge. Thank you.
