# Change Requests (SW 411)

Owners follow the team's responsibilities (see `RESPONSIBILITIES.md`).

| CR | Type | Change | Owner | Branch | Main files |
|---|---|---|---|---|---|
| CR-1 | Corrective | A customer name longer than 100 characters passes `OrderBuilder.build()`, but the column `customer_name` is `VARCHAR(100)`. Add the check in `build()` and `maxlength` in the form. The problem was reproduced on the baseline first (HTTP 500 error at payment). | Haneen | `cr1-fix-name-length` | `order/OrderBuilder.java`, `web/OrderController.java`, `templates/order.html` |
| CR-2 | Adaptive | Move from Spring Boot 3.3.5 (no longer supported) to 3.5.16 and JDK 21. Remove the version numbers repeated on each starter in `pom.xml`. Update the README (it says JDK 20). | Bushra | `cr2-upgrade-boot-java21` | `pom.xml`, `README.md` |
| CR-3 | Perfective | New "Remove" button for an item in "Your order" (today only "Start over" exists). | Munirah | `cr3-remove-item` | `order/OrderBuilder.java`, `web/OrderController.java`, `templates/order.html` |
| CR-4 | Preventive | Remove duplicated code with no change in behaviour: the total is calculated in `Order` and in `OrderBuilder`; the item names are collected in `KitchenScreen` and `OrderHistoryRepository`; the separator `"; "` is written in `KitchenScreen`, `OrderHistoryRepository` and `OrderRecord`. That is 7 repeated pieces; after the change there are 3 methods in one class. | Taif | `cr4-remove-duplication` | new `menu/ItemList.java`; `order/Order.java`, `order/OrderBuilder.java`, `notify/KitchenScreen.java`, `history/OrderHistoryRepository.java`, `history/OrderRecord.java` |

## Merge order into main
CR-2, then CR-1, then CR-4, then CR-3.
CR-1, CR-3 and CR-4 all change `OrderBuilder.java`, and CR-1 and CR-3 both change `order.html`, so a merge conflict was possible. The merges finished without conflicts.

## Known risks
- CR-2: Spring Boot 3.5 may manage a newer H2 version. The old `data` folder was tested: old orders are still shown. If an old database cannot be opened, pin the H2 version `2.2.224` in `pom.xml`.
- CR-2: Spring Boot 3.5 itself is no longer supported (end of June 2026). We chose it because moving to Spring Boot 4 is a bigger change. This is future work.
