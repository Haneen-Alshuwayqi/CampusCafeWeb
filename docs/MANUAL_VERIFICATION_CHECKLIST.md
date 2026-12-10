# Manual verification checklist (tick only after you really did it)

## A. Original system (before any change) - Haneen + Munirah
- [ ] Run the original version (tag `v3.0-baseline`) with JDK 21. Write the result of R1-R7 in `docs/TEST_CASES.md`.
- [ ] T1.0: 101-character name, takeaway, Coffee, Confirm, pay cash 50. Write what really happens and take a screenshot.
  If nothing wrong happens, tell the team before continuing (the CR-1 text must match the truth).

## B. Each change on its own branch
- [ ] CR-1 (Haneen): T1.1-T1.4, T1.2b (see `TEST_CASES.md`), then R1-R7.
- [ ] CR-2 (Bushra): Maven build on JDK 21 (T2.1), app starts (T2.2), old `data` folder opens (T2.3), `pom.xml` check (T2.4), R1-R7.
  If the old database does not open, pin H2 to 2.2.224 and write it in the report.
- [ ] CR-3 (Munirah): T3.1-T3.5, then R1-R7.
- [ ] CR-4 (Taif): T4.1-T4.5 (same totals, kitchen text and saved items as before), then R1-R7.
- [ ] Each student committed with her own Git identity and understands her `git diff`.

## C. Integrated system (main after the four merges) - Munirah
- [ ] Run R1-R7 and every CR test once more on `main`.
- [ ] Acceptance check: one person who did not write the code follows the User guide in the README from login to My orders.
- [ ] Restart the app: My orders still shows the saved orders.

## D. Git evidence - Haneen
- [ ] Repository link works for all four students and the instructor.
- [ ] Commit count of each branch (`git rev-list --count main..<branch>`) and "merged = yes" written in report table 4.1.
- [ ] Three real screenshots: branches, commit history, merges.
- [ ] No `data/`, `target/`, passwords or keys in the repository.

## E. Report - everyone
- [ ] Replace every yellow text in the Word file (submission date, repository link, commit numbers, merged column, test results, screenshots).
- [ ] Check that each phase text of your CR matches what you really did; edit it if not.
- [ ] Team contribution: confirm the percentages (proposed 25% each).
- [ ] Check the course rules on tools and disclosure; add a disclosure only if the instructor requires it.
- [ ] Save the final PDF from Word. Maximum 12 pages without appendices. File name: `SW411_O72_HaneenAlshuwayqi_Project.pdf`.

## F. Presentation (5-7 minutes) - everyone
- [ ] Replace the screenshot boxes on the Git slide and the test-result status on the testing slide with real results.
- [ ] Practice the live demo once on the final `main`. Each student demonstrates her own CR.
- [ ] Read your speaking notes and the discussion questions of your own CR.
