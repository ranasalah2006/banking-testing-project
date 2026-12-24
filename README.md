# Banking System Testing Project (CSE341 / CSE338 / CSE225)

Team: <Rana salah mohammed fawzy 24p0389>, <name 2>, <name 3>

## Run
```
mvn test                 # run all tests + generate coverage
```
Coverage report: `target/site/jacoco/index.html`
Requires JDK 17+ and Maven.

## Ownership
| Member | Folders |
|--------|---------|
| Member 1 | `test/.../blackbox`, `whitebox`, `mutation`, `mutants/`, `docs/presentation` |
| Member 2 | `test/.../state`, `test/.../ui`, `ui/`, `docs/ui-bug-list.md` |
| Member 3 | `main/.../creditscore`, `test/.../tdd`, `test/.../integration`, `docs/tdd-summary.md`, `docs/coverage-report` |

## Rules
- One branch per member, Pull Request into `main`, another member reviews.
- Test IDs: BB01, WB01, MT01, ST01, UI01, IT01, TDD01.
- Do NOT edit `Account.java` for mutation work; use `mutants/`.
