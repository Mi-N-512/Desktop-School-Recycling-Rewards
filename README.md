# Desktop-School-Recycling-Rewards

Menu captures school recycling amounts and displays rating and payback.

This is a revision exercise. It is preserved as an educational implementation; the limitations below describe its actual scope.

## Implemented behavior

- Menu captures school recycling amounts and displays rating and payback.
- Captures school recycling quantities, generates a code, reports rating and monetary reward.

## Stack and structure

Java SE; Java SE Swing/AWT. Build system: Ant. Verified with JDK 21.0.1. Original configured Java level: 1.8.

`components/` retains related source projects and their original build files; the root Ant build compiles their shared sources together. APIs and alternative entrypoints are retained without merging their algorithms.

## Prerequisites and commands

Use JDK 21 and Apache Ant 1.10+. Run from this repository root.

```text
ant compile
```

Run a selected entrypoint after a successful build (PowerShell/Windows):

```text
java -cp "build/classes;lib/*" recyclegr1152021.RecycleGr1152021
```

On Linux/macOS replace the classpath semicolon with a colon. Swing applications need a graphical desktop.

Entrypoints:

- `recyclegr1152021.RecycleGr1152021`
- `recycle.Recycle`

No meaningful original automated test suite was found. A successful build is not proof that every feature works.

## Configuration and data

No external account or secret configuration is required by the implemented code unless listed under dependencies or limitations. Local file inputs must be present in the working directory expected by the source parser.

## Verification

Build passed. Interactive application flow was not exercised. 

## Known limitations

- Two-material rating branch unreachable because first condition catches it; random code arithmetic incorrect; alternative to Recycle.
- Code generated before extrema computed; plastic-only threshold does not set rating; exit label mismatch; alternative to RecycleGr1152021.

## Source preparation and history

Published as a new clean snapshot with a GitHub noreply author. No original Git history was present in these NetBeans project folders. Source structure, build manifests, relevant assets and synthetic fixtures are retained. Original folders remain untouched. Related older copies, starters and archives are accounted for in the separate publication inventory. Related components and API variants are retained in this repository rather than split into duplicate repositories. 

Private IDE state, machine paths, personal author metadata, original personal datasets, local databases, dependencies, generated build output and archives are excluded or replaced. Local real configuration and credentials must remain ignored. No discovered credentials were used. Only a credential’s owner can revoke it; this export does not establish whether an original credential was active.
