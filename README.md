<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="docs/images/banner-dark.png">
    <img src="docs/images/banner-light.png" width="820" alt="School Recycling Rewards: Menu captures school recycling amounts and displays rating and payback.">
  </picture>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-e76f00?logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/Swing%20dialogs-6e7681" alt="Swing dialogs">
</p>

<p align="center">
  <a href="#see-it-in-action">See it in action</a> ·
  <a href="#main-features">Features</a> ·
  <a href="#build-and-run">Build and run</a> ·
  <a href="#known-limitations">Known limitations</a>
</p>

Menu captures school recycling amounts and displays rating and payback. It asks its questions in small pop-up windows and gives its answers in pop-up windows and in the console.

This is a revision exercise.

## See it in action

### Recycle

<p align="center">
  <img src="docs/images/demo-1.webp" width="640" alt="Animated walkthrough: 7 windows and the printed result. The same steps are shown below.">
</p>

<table>
  <tr>
    <td align="center" width="50%"><img src="docs/screenshots/run1-step-01.png" width="360" alt="Input window asking &quot;Please enter the school&#x27;s name:&quot; with &quot;Riverside High&quot; typed in"></td>
    <td align="center" width="50%"><img src="docs/screenshots/run1-step-02.png" width="360" alt="Input window asking &quot;Please enter the amount of paper collected:&quot; with &quot;120&quot; typed in"></td>
  </tr>
  <tr>
    <td align="center"><b>Step 1.</b> It asks “Please enter the school&#x27;s name:” Sample answer: <code>Riverside High</code></td>
    <td align="center"><b>Step 2.</b> It asks “Please enter the amount of paper collected:” Sample answer: <code>120</code></td>
  </tr>
  <tr>
    <td align="center" width="50%"><img src="docs/screenshots/run1-step-03.png" width="360" alt="Input window asking &quot;Please enter the amount of glass collected:&quot; with &quot;140&quot; typed in"></td>
    <td align="center" width="50%"><img src="docs/screenshots/run1-step-04.png" width="360" alt="Input window asking &quot;Please enter the amount of plastic collected:&quot; with &quot;60&quot; typed in"></td>
  </tr>
  <tr>
    <td align="center"><b>Step 3.</b> It asks “Please enter the amount of glass collected:” Sample answer: <code>140</code></td>
    <td align="center"><b>Step 4.</b> It asks “Please enter the amount of plastic collected:” Sample answer: <code>60</code></td>
  </tr>
  <tr>
    <td align="center" width="50%"><img src="docs/screenshots/run1-step-05.png" width="360" alt="Input window asking &quot;Enter a whole number:&quot; with &quot;2&quot; typed in"></td>
    <td align="center" width="50%"><img src="docs/screenshots/run1-step-06.png" width="360" alt="Input window asking &quot;READ (R) PAYBACK (P) EXIT (X)&quot; with &quot;P&quot; typed in"></td>
  </tr>
  <tr>
    <td align="center"><b>Step 5.</b> It asks “Enter a whole number:” Sample answer: <code>2</code></td>
    <td align="center"><b>Step 6.</b> It asks “READ (R) PAYBACK (P) EXIT (X)” Sample answer: <code>P</code></td>
  </tr>
</table>

What it prints:

```text
SCHOOL           RATING
Riverside High           2 = R750
```

### RecycleGr1152021

<p align="center">
  <img src="docs/images/demo-2.webp" width="640" alt="Animated walkthrough: 8 windows. The same steps are shown below.">
</p>

<table>
  <tr>
    <td align="center" width="50%"><img src="docs/screenshots/run2-step-01.png" width="360" alt="Input window asking &quot;MENU 1. Read the school&#x27;s data 2. Calculate the school&#x27;s Payback 3. Exit the Program&quot; with &quot;1&quot; typed in"></td>
    <td align="center" width="50%"><img src="docs/screenshots/run2-step-02.png" width="360" alt="Input window asking &quot;Enter school name&quot; with &quot;Riverside High&quot; typed in"></td>
  </tr>
  <tr>
    <td align="center"><b>Step 1.</b> It asks “MENU 1. Read the school&#x27;s data 2. Calculate the school&#x27;s Payback 3. Exit the Program” Sample answer: <code>1</code></td>
    <td align="center"><b>Step 2.</b> It asks “Enter school name” Sample answer: <code>Riverside High</code></td>
  </tr>
  <tr>
    <td align="center" width="50%"><img src="docs/screenshots/run2-step-03.png" width="360" alt="Input window asking &quot;Enter paper amount&quot; with &quot;120&quot; typed in"></td>
    <td align="center" width="50%"><img src="docs/screenshots/run2-step-04.png" width="360" alt="Input window asking &quot;Enter glass amount&quot; with &quot;140&quot; typed in"></td>
  </tr>
  <tr>
    <td align="center"><b>Step 3.</b> It asks “Enter paper amount” Sample answer: <code>120</code></td>
    <td align="center"><b>Step 4.</b> It asks “Enter glass amount” Sample answer: <code>140</code></td>
  </tr>
  <tr>
    <td align="center" width="50%"><img src="docs/screenshots/run2-step-05.png" width="360" alt="Input window asking &quot;Enter plastic amount&quot; with &quot;160&quot; typed in"></td>
    <td align="center" width="50%"><img src="docs/screenshots/run2-step-07.png" width="360" alt="Message window: &quot;i-11.7 with a rating of 3 will get payback R1000.0&quot;"></td>
  </tr>
  <tr>
    <td align="center"><b>Step 5.</b> It asks “Enter plastic amount” Sample answer: <code>160</code></td>
    <td align="center"><b>Step 7.</b> It answers: “i-11.7 with a rating of 3 will get payback R1000.0”</td>
  </tr>
</table>

<details>
<summary><b>About these pictures</b></summary>

- The pictures come from the real program, run on a separate hidden desktop with sample input.
- The answers typed in are made up.

</details>

## Main features

- Menu captures school recycling amounts and displays rating and payback.
- Captures school recycling quantities, generates a code, reports rating and monetary reward.

## Build and run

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

## Known limitations

- Two-material rating branch unreachable because first condition catches it; random code arithmetic incorrect; alternative to Recycle.
- Code generated before extrema computed; plastic-only threshold does not set rating; exit label mismatch; alternative to RecycleGr1152021.

<details>
<summary><b>Technical notes</b></summary>

### Stack and structure

Java SE; Java SE Swing/AWT. Build system: Ant. Verified with JDK 21.0.1. Original configured Java level: 1.8.

`components/` retains related source projects and their original build files; the root Ant build compiles their shared sources together. APIs and alternative entrypoints are retained without merging their algorithms.

### Configuration and data

No external account or secret configuration is required by the implemented code unless listed under dependencies or limitations. Local file inputs must be present in the working directory expected by the source parser.

### Verification

Build passed.

### Source preparation and history

Published as a new clean snapshot with a GitHub noreply author. No original Git history was present in these NetBeans project folders. Source structure, build manifests, relevant assets and synthetic fixtures are retained. Original folders remain untouched. Related older copies, starters and archives are accounted for in the separate publication inventory. Related components and API variants are retained in this repository rather than split into duplicate repositories. 

Private IDE state, machine paths, personal author metadata, original personal datasets, local databases, dependencies, generated build output and archives are excluded or replaced. Local real configuration and credentials must remain ignored. No discovered credentials were used. Only a credential’s owner can revoke it; this export does not establish whether an original credential was active.

</details>
