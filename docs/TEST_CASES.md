# Test cases

## Status legend
- **Done** = executed and passed (Java 21). **Pending** = not yet executed; the team must run it and write the real result.
- Rows with `-` in "Actual" and "Pass/Fail" are pending.

## Component-level tests already executed (Java 21)
These tests ran on the Java classes (no browser, no database). The first row was run on the original class, the others on the maintained classes.

| ID | CR | Test | Result |
|---|---|---|---|
| C1.0 | CR-1 | Original `OrderBuilder`: a 101-character name is accepted although `customer_name` allows 100 | Defect confirmed |
| C1.1 | CR-1 | Maintained `OrderBuilder`: a 101-character name is rejected | Pass |
| C1.2 | CR-1 | Maintained `OrderBuilder`: a 100-character name is accepted | Pass |
| C1.3 | CR-1 | Maintained `OrderBuilder`: a normal name is accepted | Pass |
| C3.1 | CR-3 | Order with Coffee and Tea: remove Coffee leaves Tea, total 8 SAR | Pass |
| C3.2 | CR-3 | Invalid item index: the order does not change | Pass |
| C3.3 | CR-3 | Remove the last item: empty order, total 0 | Pass |
| C4.1 | CR-4 | Draft and final order totals are correct | Pass |
| C4.2 | CR-4 | Item descriptions are combined correctly | Pass |
| C4.3 | CR-4 | Kitchen notification messages are the same as before | Pass |
| C4.4 | CR-4 | Saved item text is split back into items correctly | Pass |

CR-2: the patch was applied without conflicts. The Maven build, running the app and the database check are **pending** (T2.1-T2.5).
All four patches were applied to one integrated copy without conflicts.
The web tests below (browser, database) and the regression tests R1-R7 are **pending**.

Run each web test yourself. Write the **actual result** and **Pass/Fail** only after you really ran it. Leave "-" until then.
Open http://localhost:8090 (see README to run).

## Regression tests (run on the baseline first, then after every CR and after the final merge)

| ID | Steps | Expected | Actual | Pass/Fail |
|---|---|---|---|---|
| R1 | Create account `sara` / `secret1`, log in | Goes to New order page | - | - |
| R2 | New order, click Confirm order with nothing filled | Red message lists what is missing | - | - |
| R3 | Name Sara, Dine-in, table 3, Save details; Choose Coffee; + Extra shot twice | Price 12.00 -> 16.00 -> 20.00 | - | - |
| R4 | Add to order, Confirm; Pay cash 10, then cash 50 | 10: not enough cash. 50: success, change 30.00 | - | - |
| R5 | New takeaway order (tea + extra milk); pay with Test card declined, then approved | Declined message, then success | - | - |
| R6 | Orders page: Next until COMPLETED | Kitchen and customer screens show different messages | - | - |
| R7 | Open My orders; stop and start the app; open My orders again | Both orders listed with items, payment, status; still there after restart | - | - |

## CR-1 (Corrective)

| ID | Steps | Expected | Actual | Pass/Fail |
|---|---|---|---|---|
| T1.0 | **On the baseline:** name of 101 characters, takeaway, Coffee, confirm, pay cash 50 | Record what really happens (screenshot). This is the defect evidence. | - | - |
| T1.1 | After fix: name of exactly 100 characters, pay | Order placed and saved in My orders | - | - |
| T1.2 | After fix: paste a name of 101 characters into the field | The field keeps only 100 characters | - | - |
| T1.2b | After fix: in the browser, right-click the field > Inspect, delete the `maxlength` attribute, type 101 characters, Confirm order | Red message: customer name must be at most 100 characters; no payment page | - | - |
| T1.3 | Normal short name | Works as before | - | - |
| T1.4 | Run R1-R7 | All pass | - | - |

## CR-2 (Adaptive)

| ID | Steps | Expected | Actual | Pass/Fail |
|---|---|---|---|---|
| T2.1 | Build the project with JDK 21 | Build succeeds | - | - |
| T2.2 | Run the app | "Campus Cafe is running." and the login page opens | - | - |
| T2.3 | Copy the `data` folder made by the baseline, run the new version, log in with the old account | Old account works; old orders are in My orders | - | - |
| T2.4 | Open `pom.xml` | Parent is 3.5.16; no version repeated on the Spring starters | - | - |
| T2.5 | Run R1-R7 | All pass | - | - |

## CR-3 (Perfective)

| ID | Steps | Expected | Actual | Pass/Fail |
|---|---|---|---|---|
| T3.1 | Add Coffee and Tea; click Remove on Coffee | Only Tea is left; total is updated | - | - |
| T3.2 | Remove the last item | "No items yet." is shown | - | - |
| T3.3 | Add two items, remove one, Confirm | Payment page shows only the remaining item and the right total | - | - |
| T3.4 | Confirm (go to Payment), go back to New order, remove an item, Confirm again | Payment page shows the updated order | - | - |
| T3.5 | Run R1-R7 | All pass | - | - |

## CR-4 (Preventive)

| ID | Steps | Expected | Actual | Pass/Fail |
|---|---|---|---|---|
| T4.1 | Order with extras; check totals on New order and Payment pages | Same totals as before | - | - |
| T4.2 | Place an order with a note; read the kitchen screen | Same message text as before | - | - |
| T4.3 | My orders for an order with several items | Same item list as before | - | - |
| T4.4 | Search the code for the repeated total loop and repeated item-name loop | Each now exists in one place only | - | - |
| T4.5 | Run R1-R7 | All pass | - | - |
