# AI declaration (A2 Lost & Found)

Course 681180, Mobile Application Development, Colman College.
Pair: Shira Amrani (ShiAmrani) and Eliran (EliranS1009).

We used AI coding agents in this assignment, as the course allows and expects.
We checked what they produced, and each of us can explain every line without the agent.

## Tools
| Who | Tool | Model |
| --- | --- | --- |
| Shira | Claude Code (Claude desktop app) | Claude Opus 5.5 and 5.6 |
| Eliran | GitHub Copilot in VS Code, agent mode | _Eliran: fill in_ |

## What the agents did, and what we did

### Eliran: spec, model, list and details screens (PR 1)
- The agent wrote `SPEC.md`, `CLAUDE.md` and the project skeleton, the `LostItem` model, `ItemRepository` with its first 5 tests, and the list and details screens.
- _Eliran: fill in what you did and checked yourself._

### Shira: new item and edit screens, README (PR 2)
- **Screens.** The agent wrote the form (`ItemForm.kt`), `NewItemActivity`, `EditItemActivity` and `README.md`.
- **Duplicate ids.** We decided together to block two items with the same id, and that title and id are required. The agent wrote the check, its 3 tests and the text in `SPEC.md`.
- **Review of PR 1.** The agent built and ran Eliran's code and wrote the review. I approved it, and the agent posted it from my GitHub account. It found that the details screen did not scroll in landscape; the agent also wrote that fix.
- **REVIEW_LOG.** I wrote entry 1 in my own words.
- **My own check.** I ran the app myself and gave comments on it.

## How we checked the agents' work
- **Tests.** `./gradlew test` passes (8 unit tests of `ItemRepository`).
- **Build and lint.** `./gradlew assembleDebug` passes, and `./gradlew lintDebug` has no errors.
- **Running the app.** Shira's agent ran it on an Android 16 emulator: list, checkbox, new item, details, edit, delete, duplicate ids, rotation, landscape, font 200% and dark mode. Shira also ran the app herself. _Eliran: add what you ran yourself._
- **Review.** _Fill in after both Pull Requests are reviewed and merged._
- **REVIEW_LOG.md.** The agents' mistakes that we caught are logged there, with the rule we added to `CLAUDE.md`.

## Git and GitHub
- In Shira's part, the agent ran the git and GitHub commands (commits, pushes, Pull Request text and the review) after Shira asked it to. Its commits end with a `Co-Authored-By: Claude` line.
- No secrets or keys were given to the agents or put in the repo.
