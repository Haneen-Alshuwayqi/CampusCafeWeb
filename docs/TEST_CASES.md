# Test cases and results

All results below were really executed. Component tests ran on the Java classes (Java 21, no browser, no database).
Browser tests ran on a laptop with Maven 3.9.16 and JDK 25.0.1 (the `pom.xml` targets Java 21). The app was opened at http://localhost:8090.

## Component tests

| ID | CR | Test | Result |
|---|---|---|---|
| C1.0 | CR-1 | Original `OrderBuilder`: a 101-character name is accepted although `customer_name` allows 100 | Defect confirmed |
| C1.1 | CR-1 | Maintained `OrderBuilder`: a 101-character name is rejected | Pass |
| C1.2 | CR-1 | Maintained `OrderBuilder`: a 100-character name is accepted | Pass |
| C1.3 | CR-1 | Maintained `OrderBuilder`: a normal name is accepted | Pass |
| C3.1 | CR-3 | Coffee and Tea: remove Coffee leaves Tea, total 8 SAR | Pass |
| C3.2 | CR-3 | Wrong item index: the order does not change | Pass |
| C3.3 | CR-3 | Remove the last item: empty order, total 0 | Pass |
| C4.1 | CR-4 | Draft and final order totals are correct | Pass |
| C4.2 | CR-4 | Item descriptions are combined correctly | Pass |
| C4.3 | CR-4 | Kitchen notification messages are the same as before | Pass |
| C4.4 | CR-4 | Saved item text is split back into items correctly | Pass |

## Browser tests of each change

| ID | CR | Test | Result |
|---|---|---|---|
| T1.0 | CR-1 | Original version (`v3.0-baseline`): a 101-character name, pay at the payment page | HTTP 500 error page at payment (defect reproduced) |
| T1.1 | CR-1 | Maintained version: a 100-character name, paid with cash | Order saved |
| T1.2 | CR-1 | Maintained version: paste 120 characters into the name field | Field keeps only 100 characters |
| T1.3 | CR-1 | Normal name, cash 50 | Order saved, change 20 |
| T2.1 | CR-2 | Build with Maven and start the app | Pass |
| T2.2 | CR-2 | Old order saved by the previous version is shown in My orders; a new order is saved | Pass |
| T3.1 | CR-3 | Coffee and Tea, Remove Tea | Only Coffee is left, total 12.00 |
| T3.2 | CR-3 | Tea only after Remove | Total 8.00 |
| T3.3 | CR-3 | Remove the last item | Empty order |
| T3.4 | CR-3 | Pay the order with cash 10 | Success, change 2.00 |
| T4.1 | CR-4 | Chicken sandwich and Coffee with extra milk | Total 32.00, cash 50, change 18 |
| T4.2 | CR-4 | Kitchen screen and My orders text | "Chicken sandwich; Coffee + extra milk", as before |

The wrong item index (C3.2) was tested at component level only.

## Regression tests on the merged `main`

| ID | Test | Result |
|---|---|---|
| R1 | Sign up and log in with a new account | Pass |
| R2 | Confirm an empty form | Message lists what is missing. Pass |
| R3 | Extra milk on Coffee | Pass |
| R4 | Cash too low (0.00 and 2.00 given), then cash 50 | Not-enough-cash message, then success with change. Pass |
| R5 | Approved test card and declined test card | Success, then declined message. Pass |
| R6 | Status PLACED, PREPARING, READY, COMPLETED | Kitchen and customer messages shown. Pass |
| R7 | My orders after restarting the app | Older orders still shown. Pass |
| M1 | Merged `main`: 100-character name, remove one of two items, cash payment | Order saved. Pass |
| M2 | Order with a note | Note shown on the kitchen screen. Pass |
