# Git workflow used in this project (SW 411)

Every student committed her own work under her own Git identity. The first commit ("SW411 Baseline", tag `v3.0-baseline`) is the original code, imported without changes. It was never rewritten.

## Branches (one per change request)
| Student | Branch | Commits |
|---|---|---|
| Haneen | `cr1-fix-name-length` | 2 |
| Bushra | `cr2-upgrade-boot-java21` | 1 |
| Munirah | `cr3-remove-item` | 2 |
| Taif | `cr4-remove-duplication` | 2 |

## Merge into `main`
The team leader merged each branch with `git merge --no-ff`, in this order: CR-2, CR-1, CR-4, CR-3.
CR-1, CR-3 and CR-4 all change `OrderBuilder.java`. All four merges finished without conflicts.

## After the merges
- Bushra updated `README.md` (user guide and maintenance changes).
- Taif added `docs/metrics_after.txt` with `python tools/count_metrics.py`.
- The final version is tagged `v3.1-maintained`.

## Useful commands
```
git branch -a
git log --oneline --graph --all --decorate
git log --merges --oneline
git rev-list --count main..<branch-name>
git archive --format=zip --prefix=CampusCafeWeb/ -o SW411_O72_HaneenAlshuwayqi_Project_Source.zip main
```
