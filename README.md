# TechClinic Learning

An independent personal engineering learning repository with no official affiliation with TechClinic. Build fundamentals, independent problem-solving, design skills and company-independent interview readiness, then apply them to SaaS engineering.

Use Java 21, Maven, VS Code, Git, Markdown and Mermaid. [TechClinic](https://www.techclinic.io/home) is the primary reference. Use official Java documentation, LeetCode and other reliable resources as needed.

[Read the engineering notebook](learning/NOTES.md) · Weekly DSA, LLD and HLD notes and roadmap previews.

## Structure

- [DSA](dsa/README.md) contains problem implementations and notes.
- [LLD](lld/README.md) contains object-oriented exercises and design notes.
- [HLD](hld/README.md) contains fundamentals and case studies, with Java experiments where helpful.
- [Learning](learning/) contains weekly plans, reusable templates and generalized workplace applications.
- [Roadmap](ROADMAP.md), [curriculum](CURRICULUM.md) and [history](ROADMAP_HISTORY.md) hold the flexible plan, source mapping and major changes.

## Quick start

Install a Java 21 JDK, Git and VS Code. Open the workspace root in VS Code and install the recommended extensions. Accept Java project import, then choose **Run** or **Debug** above the demo's `main` method. Use **Tasks: Run Task** for the full reactor or a single module. See [Setup](SETUP.md) for shell-specific commands and wrapper bootstrap.

If the wrapper scripts are absent, follow [Wrapper bootstrap](SETUP.md#wrapper-bootstrap) before running the compile tasks.

```powershell
.\mvnw.cmd clean compile
java -cp dsa/target/classes io.github.badrinathan.techclinic.dsa.EnvironmentDemo
```

Use `mvnw.cmd clean compile` in Command Prompt and `./mvnw clean compile` on Linux, macOS or WSL.

## Learning and progress

Start with `WEEK 1` and use `TODAY` to plan a session. Attempt exercises before asking for hints or review. Keep implementations and technical notes in Git. Record actual durations, attempts, confidence, revisions and assessments in the existing Google Sheets tracker. Keep its link in the ignored `.local/tracker.md`. Use `END SESSION` for entries based on what you did. Start with the [Week 1 plan](learning/weeks/week-01.md).

Review the staged files before any commit, and check that personal and workplace information stays private. See [manual GitHub publishing](SETUP.md#manual-github-publishing).

## Learning commands

| Command | Behavior |
|---|---|
| WEEK N | Generate or resume a weekly plan. |
| TODAY | Recommend a session based on objectives, time and pending revisions. |
| LEARN | Explain a concept from fundamentals. |
| PRACTICE | Scaffold an exercise with unfinished solution methods. |
| HINT | Give the next progressive hint. |
| DRY RUN | Trace an approach on an example. |
| REVIEW | Review an implementation or design. |
| RUN | Compile and execute a Java demonstration. |
| SOLUTION | Give a complete solution on explicit request. |
| OPTIMIZE | Discuss improvements and alternatives. |
| DESIGN LLD | Guide an object-oriented design exercise. |
| DESIGN HLD | Guide a system design exercise. |
| INTERVIEW | Conduct a mock interview. |
| ASSESS | Evaluate understanding. |
| REVISE | Practice active recall. |
| DEEP DIVE | Explore a concept in more depth. |
| APPLY | Suggest a workplace application. |
| STATUS | Summarize known progress and next actions. |
| END SESSION | Prepare Google Sheets updates. |
| WEEKLY REVIEW | Review progress and weak areas. |
| ADD TOPIC | Add a learning topic. |
| REMOVE TOPIC | Remove or defer an active topic and preserve its history. |
| REORDER | Change the learning sequence. |
| REPLAN | Adjust the remaining roadmap. |
| EXTEND | Extend the learning timeline. |
| PAUSE | Pause learning or a topic. |
| RESUME | Resume from the latest known state. |
| EXPLORE | Study a topic outside the plan. |
| SYNC | Align the curriculum with supplied materials. |
| ADD MODULE | Evaluate and add a module when needed. |

Equivalent natural-language requests work too.
