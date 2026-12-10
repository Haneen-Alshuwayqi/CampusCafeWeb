# Campus Cafe

A small local web application for a university café, written in Java with Spring Boot.
Users create an account, build a dine-in or takeaway order, add extras to items, pay with cash or a simulated test card, follow the order on a kitchen screen and a customer screen, and see their saved orders on the **My orders** page.

The app runs only on your own computer (`localhost`). It is not deployed online and no real payment is made.

## Authors

**Original project (SW 423 Design Patterns):**

| Member | Patterns | Main files |
|---|---|---|
| Haneen Alshuwayqi | Builder (Creational) | `order/OrderBuilder.java`, `order/Order.java`, Builder part of `web/OrderController.java` |
| Munirah Almousa | Decorator (Structural) | `menu/*.java`, Decorator part of `web/OrderController.java` |
| Taif Alshehri | Strategy (Behavioral) and Observer (Behavioral) | `payment/*.java`, `notify/*.java`, `history/HistoryRecorder.java`, `web/StatusController.java`, status part of `order/Order.java` |

**Maintenance version (SW 411, Section O72):**

| Student Name | Student ID | Responsibility |
|---|---|---|
| Haneen Abdulrahman Alshuwayqi (team leader) | 445009182 | Reverse engineering, CR-1 |
| Bushra Mohammad Almughirah | 445009189 | Documentation, CR-2 |
| Munirah Ahmed Almousa | 445009156 | System testing, CR-3 |
| Taif Mohammed Alshehri | 445009713 | Evaluation and reflection, CR-4 |

The original design-pattern code and its authors are not changed. The original version is kept in Git with the tag `v3.0-baseline`.

## What you need

- JDK 21.
- Apache NetBeans with Maven support (or Maven in a terminal).
- Internet the **first** time you run the project, so Maven can download Spring Boot, Spring Security and the H2 database driver. After that it works offline.
- No database installation is needed. H2 is an embedded database inside the app.

## How to run

**In NetBeans**
1. **File → Open Project…** and select the `CampusCafeWeb` folder (the one with `pom.xml`).
2. Right-click the project → **Run**.
3. Wait for `Campus Cafe is running.` in the Output window.
4. Open **http://localhost:8090** in Chrome or Edge.
5. To stop the app, click the red **Stop** square in the Output window.

**In a terminal** (Maven installed): run `mvn spring-boot:run` in the `CampusCafeWeb` folder, then open http://localhost:8090.

The first run creates a `data` folder with the database file. Accounts and paid orders are kept there. To start with an empty database, stop the app and delete the `data` folder.

## User guide

1. **Create an account.** On the login page click **Create one**. The username has 3–20 characters (letters, numbers, dots, underscores). The password has at least 6 characters. Then log in.
2. **New order** (page 1).
   - Type the customer name (maximum 100 characters), choose **Dine-in** (table 1–20) or **Takeaway**, add an optional note, and click **Save details**.
   - In the menu click **Choose** on an item: Coffee 12.00, Tea 8.00, Chicken sandwich 18.00 SAR.
   - Add extras: extra milk +2.00 (coffee, tea), extra shot +4.00 (coffee), cheese +3.00 (sandwich). Click **Add to order**.
   - In **Your order**, click **Remove** next to an item to delete only that item, or **Start over** to clear everything.
   - Click **Confirm order**. If something is missing, a red message tells you what.
3. **Payment** (page 2). Pay by **Cash** (the amount must be at least the total; the change is shown) or by the simulated **Test card** (approved or declined). **Back to edit the order** returns to page 1.
4. **Orders & screens** (page 3). Click **Next** to move an order through PLACED → PREPARING → READY → COMPLETED. The kitchen screen and the customer screen show a different message for each change.
5. **My orders.** Shows your saved orders with items, total, payment method and latest status. They stay after the app restarts.
6. Click **Log out** when you finish.

## Changes in this maintenance version (SW 411)

| CR | Type | What changed | Main files |
|---|---|---|---|
| CR-1 | Corrective | A customer name longer than 100 characters is rejected (the database column holds 100). The name field also has a 100-character limit. | `order/OrderBuilder.java`, `web/OrderController.java`, `templates/order.html` |
| CR-2 | Adaptive | Moved to Spring Boot 3.5.16 and JDK 21. Version numbers repeated in `pom.xml` were removed. | `pom.xml`, `README.md` |
| CR-3 | Perfective | New **Remove** button for each item in the order. | `order/OrderBuilder.java`, `web/OrderController.java`, `templates/order.html` |
| CR-4 | Preventive | Repeated code (total price, item text, the `"; "` separator) moved into one class, `menu/ItemList.java`. Behaviour is the same. | `menu/ItemList.java`, `order/Order.java`, `order/OrderBuilder.java`, `notify/KitchenScreen.java`, `history/OrderHistoryRepository.java`, `history/OrderRecord.java` |

More documents are in the `docs/` folder: change requests, test cases, Git workflow, responsibilities, the recovered design diagram and the before/after metrics.

## Problems and solutions

| Problem | Solution |
|---|---|
| Port 8090 is already in use | Stop the other run of the app (red **Stop** square), then run again. |
| The login page does not open | Check that the Output window shows `Campus Cafe is running.` and use http://localhost:8090. |
| Maven cannot download libraries | Connect to the Internet for the first run. |
| An old `data` folder does not open after upgrading | Delete the `data` folder (this removes old accounts and orders). See "Known risks" in `docs/CHANGE_REQUESTS.md`. |
| Today's orders are gone after a restart | This is expected. Today's orders and the screens are kept in memory; **My orders** is saved in the database. |

## Project structure

```
src/main/java/campuscafe/
  CafeApplication.java   starts the web server (Spring Boot)
  menu/                  CafeItem, Coffee, Tea, Sandwich, AddOn, ExtraMilk, ExtraShot, Cheese, Menu, ItemList
  order/                 OrderBuilder, Order, OrderType, OrderStatus
  payment/               PaymentMethod, CashPayment, CardPayment, Checkout, PaymentResult
  notify/                StatusNotifier, OrderListener, KitchenScreen, CustomerScreen
  history/               HistoryRecorder, OrderHistoryRepository, OrderRecord
  web/                   CafeStore, OrderController, StatusController, HistoryController,
                         AccountController, SecurityConfig
src/main/resources/
  templates/             login, register, order, payment, orders, history, fragments (Thymeleaf pages)
  static/style.css       page styling
  schema.sql             creates the users, authorities and order_history tables
  application.properties port 8090, H2 database file, English number format
uml/                     PlantUML source and PNG for each of the four patterns (original project)
docs/                    maintenance documents (SW 411)
tools/count_metrics.py   counts files, lines and methods (same rules for both versions)
```

## Design patterns (original project)

| Pattern | Roles → our classes |
|---|---|
| Builder | Builder = `OrderBuilder`, Product = `Order`, Client = `OrderController` |
| Decorator | Component = `CafeItem`, Concrete components = `Coffee`, `Tea`, `Sandwich`, Decorator = `AddOn`, Concrete decorators = `ExtraMilk`, `ExtraShot`, `Cheese` |
| Strategy | Strategy = `PaymentMethod`, Concrete strategies = `CashPayment`, `CardPayment`, Context = `Checkout` |
| Observer | Subject = `StatusNotifier`, Concrete subject = `Order`, Observer = `OrderListener`, Concrete observers = `KitchenScreen`, `CustomerScreen`, `HistoryRecorder` |

## Accounts and database

- Login and page protection use **Spring Security**. Every page except login and register needs a logged-in user. Passwords are saved as **BCrypt hashes**.
- When an order is paid, `HistoryRecorder` saves a copy in the `order_history` table. Order numbers continue after the last saved order when the app restarts.
- To look inside the database: log in, open http://localhost:8090/h2-console, use JDBC URL `jdbc:h2:file:./data/campuscafe`, user `sa`, empty password.
- Payments are simulated. No card number is asked for or stored.
