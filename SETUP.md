# Setup

Install a Java 21 JDK, Git and VS Code. Use a Java 21 distribution such as [Eclipse Temurin](https://adoptium.net/temurin/releases/?version=21). In a new terminal run `java -version` and `javac -version` and confirm both resolve to JDK 21. If Maven selects another JDK, set `JAVA_HOME` to your JDK root in your environment and ensure its `bin` directory is on `PATH`.

## Wrapper bootstrap

If `mvnw` is missing, generate the official script-only wrapper from the project root using an installed Maven and access to Maven Central.

```text
mvn org.apache.maven.plugins:maven-wrapper-plugin:3.3.4:wrapper "-Dtype=only-script" "-Dmaven=3.9.12"
```

The wrapper downloads its pinned Maven distribution on first use and needs network access for uncached plugins. Once generated, use the wrapper for normal builds. If the Maven cache is unwritable, pass `"-Dmaven.repo.local=.local/maven-repository"` as a Maven command-line option. Set `MAVEN_USER_HOME` to a writable local location if the wrapper distribution cache itself is unwritable.

## Windows PowerShell

Install Windows builds of the JDK, Git and VS Code, then open the project root in a fresh terminal.

```powershell
.\mvnw.cmd clean compile
java -cp dsa/target/classes io.github.badrinathan.techclinic.dsa.EnvironmentDemo
```

## Windows Command Prompt

Use the same Windows prerequisites and navigate to the project root with `cd /d`.

```cmd
mvnw.cmd clean compile
java -cp dsa/target/classes io.github.badrinathan.techclinic.dsa.EnvironmentDemo
```

## Linux

Install a Java 21 JDK and Git through your distro or use a Temurin archive for your architecture. Install VS Code for your distribution.

```sh
./mvnw clean compile
java -cp dsa/target/classes io.github.badrinathan.techclinic.dsa.EnvironmentDemo
```

## macOS

Install a Java 21 JDK for Apple Silicon or Intel as appropriate, Git and VS Code. If needed, select Java 21 for the shell with `export JAVA_HOME="$(/usr/libexec/java_home -v 21)"`. Run the Linux commands above.

## Optional WSL

Install the Linux JDK and Git inside the distribution. Open the workspace through the VS Code WSL extension and run the Linux commands in a WSL terminal.

## VS Code

Install Language Support for Java by Red Hat, Debugger for Java, Maven for Java, Markdown All in One and Mermaid Chart from workspace recommendations. Recent VS Code releases also render Mermaid directly in Markdown Preview. Platform builds of the Java extension bundle a tooling runtime. The universal build requires a Java 21 or newer tooling JDK supplied via your environment or local VS Code user settings. Keep the project compiler set to release 21.

Open the repository root and wait for Maven import. In `EnvironmentDemo.java`, use **Run** or **Debug** above `main`. Set a breakpoint before Debug to step through the method. Use **Tasks: Run Task** for **Compile all modules**, **Compile DSA module**, **Compile LLD module** or **Compile HLD module**. The shell equivalent for one module is the wrapper command with `-pl dsa compile`, substituting `lld` or `hld` as needed.

If Run and Debug are missing, confirm extension activation and project import, then use **Java: Configure Java Runtime**. If Maven downloads fail, check access to Maven Central or use your approved mirror. If a Unix checkout gives a permission error, run `chmod +x mvnw` and check its Git executable bit before publishing.

### Run the Two Sum demo

The VS Code Extension Pack for Java (`vscjava.vscode-java-pack`) was installed locally. It includes Language Support for Java by Red Hat and Debugger for Java, which provide Java project support and the **Run | Debug** controls above `main`. Java 21 was already available.

Open the repository root in VS Code. If the controls are missing after installation, run **Developer: Reload Window** from the Command Palette and wait for Java project import. Open [LC1TwoSum.java](dsa/src/main/java/io/github/badrinathan/techclinic/dsa/arrays/basics/LC1TwoSum.java) and select **Run** above `main`.

You can also run the demo directly from the repository root with Java 21:

```text
java dsa/src/main/java/io/github/badrinathan/techclinic/dsa/arrays/basics/LC1TwoSum.java
```

The demo prints three sample cases and reports that `twoSum` is unfinished.

## Google Sheets tracking

Read or update the existing tracker through the ignored `.local/tracker.md` link. On `END SESSION`, use the following fields for relevant tabs and prepare manual entries if access is unavailable.

| Tab | Fields |
|---|---|
| Daily Log | Date, learning week, minutes by DSA/LLD/HLD/revision, learning, next action |
| DSA Problems | Problem, pattern, difficulty, status, attempts, confidence, last practiced, GitHub reference or notes |
| LLD Tracker / HLD Tracker | Topic, overall and exercise status, confidence, last studied, next revision, artifact, takeaways and gaps |
| Revision | Category, topic, last review, next interval, recall notes |
| Mistakes | Topic, mistake, root cause, correct understanding, prevention |
| Workplace & Mocks | Activity, assessment feedback, practical application, improvement areas |
| Roadmap | Weekly DSA topic status and applicable changes to the plan |

The Dashboard and Roadmap derive LLD and HLD status from their trackers. DSA problem counts are automatic. Record weekly DSA topic status separately in Roadmap. Use confidence 1 for unfamiliar, 2 for understanding with guidance, 3 for explaining independently, 4 for implementing or designing independently and 5 for explaining, optimizing and handling follow-ups. Record actual study and evidence of learning.

## Manual GitHub publishing

Generate the wrapper and verify that compilation works. Create an empty GitHub repository when ready, then run these commands from the project root. Review staged files and the executable mode before committing.

```text
git init -b main
git check-ignore .local/tracker.md TECHCLINIC_MASTER_PROMPT.md
git add .
git update-index --chmod=+x mvnw
git ls-files --stage mvnw
git diff --cached --stat
git diff --cached
git commit -m "Initialize Java learning workspace"
git remote add origin https://github.com/YOUR-ACCOUNT/YOUR-REPOSITORY.git
git push -u origin main
```
