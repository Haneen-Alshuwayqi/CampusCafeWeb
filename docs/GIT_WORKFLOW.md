# Git workflow (SW 411)

Every student uses her own Git identity and commits only the work she did.
Do not change the baseline commit and do not rewrite history after pushing.

## 0. One time, on each student's computer
```
git config --global user.name  "Your Full Name"
git config --global user.email "your.email@example.com"
```

## 1. Haneen (team leader): publish the repository
1. Create an empty repository on GitHub (no README). Add the other three students as collaborators.
2. In the project folder (it already has the baseline commit and the tag `v3.0-baseline`):
```
git status
git add .gitignore README.md docs tools
git commit -m "Add maintenance documents, test cases and metrics script"
git remote add origin <repository-link>
git push -u origin main
git push origin v3.0-baseline
```
The first commit ("Baseline") is the original code, imported without changes. It is the version used for the Before/After comparison.

## 2. Every student: get the project and create her branch
```
git clone <repository-link>
cd CampusCafeWeb
git switch -c <branch-name>
```
| Student | Branch |
|---|---|
| Haneen | `cr1-fix-name-length` |
| Bushra | `cr2-upgrade-boot-java21` |
| Munirah | `cr3-remove-item` |
| Taif | `cr4-remove-duplication` |

Apply your change (see your guide), read `git diff`, run the app, run your tests, then commit in small steps with clear messages and push:
```
git add <changed files>
git commit -m "CR-N: what you changed"
git push -u origin <branch-name>
```

## 3. Count the commits of each branch (for report table 4.1)
```
git rev-list --count main..<branch-name>
```

## 4. Haneen: merge into main
Order: CR-2, CR-1, CR-4, CR-3 (CR-1, CR-3 and CR-4 all change `OrderBuilder.java`).
```
git switch main
git pull
git merge --no-ff cr2-upgrade-boot-java21 -m "Merge CR-2 into main"
git merge --no-ff cr1-fix-name-length     -m "Merge CR-1 into main"
git merge --no-ff cr4-remove-duplication  -m "Merge CR-4 into main"
git merge --no-ff cr3-remove-item         -m "Merge CR-3 into main"
git push origin main
```
If Git reports a CONFLICT: open the file, keep both changes, remove the `<<<<<<<` markers, then `git add <file>` and `git commit`. Run the regression tests again.
Merge only after the owner's tests of that branch passed.

## 5. After the merges, on main
**Bushra (documentation):** replace `README.md` with the final README from her package, then
```
git pull
git add README.md
git commit -m "Docs: update README with user guide and maintenance changes"
git push origin main
```
**Taif (evaluation):**
```
git pull
python3 tools/count_metrics.py > docs/metrics_after.txt
git add docs/metrics_after.txt
git commit -m "Add after-maintenance metrics"
git push origin main
```
**Haneen (leader):** tag the final version:
```
git pull
git tag v3.1-maintained
git push origin v3.1-maintained
```

## 6. Screenshots for the report (real repository only)
1. `git branch -a`
2. `git log --oneline --graph --all --decorate`
3. The merge: the output of step 4, or `git log --merges --oneline`, or the GitHub page of the merged branches.

## 7. Source code for Blackboard
```
git archive --format=zip --prefix=CampusCafeWeb/ -o SW411_O72_HaneenAlshuwayqi_Project_Source.zip main
```
This ZIP has only the tracked files: no `data/`, no `target/`, no `.git`.
Also write the repository link in Appendix B of the report.

## 8. Optional check
Compare your final `main` with the reference copy `CampusCafeWeb_maintained.zip` (unzip it next to your clone):
```
diff -r -q --exclude=.git --exclude=data --exclude=target CampusCafeWeb CampusCafeWeb_maintained/CampusCafeWeb
```
Differences are fine if you wrote your own code or messages differently. Read each one and understand why.
