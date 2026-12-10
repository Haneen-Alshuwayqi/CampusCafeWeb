# Campus Cafe — SW 423 Design Patterns Group Project

A small local web application for a university café, built with Java and Spring Boot. Users create an account and log in, build a dine-in or takeaway order, add extras to items, pay with a simulated cash or test-card payment, follow the order on a kitchen screen and a customer screen, and see their saved orders on the **My orders** page.

The app runs only on your own computer (`localhost`). It is not deployed online and no real payment is made.

## Team

| Member | Patterns | Main files |
|---|---|---|
| Haneen Alshuwayqi | Builder (Creational) | `order/OrderBuilder.java`, `order/Order.java`, Builder part of `web/OrderController.java` |
| Munirah Almousa | Decorator (Structural) | `menu/*.java`, Decorator part of `web/OrderController.java` |
| Taif Alshehri | Strategy (Behavioral) and Observer (Behavioral) | `payment/*.java`, `notify/*.java`, `history/HistoryRecorder.java`, `web/StatusController.java`, status part of `order/Order.java` |

## Prerequisites

- JDK 21 (LTS). The project uses Spring Boot 3.5.16, which needs JDK 17 or newer.
- Apache NetBeans with Maven support (built in).
- Internet connection the **first** time you run this version, so Maven can download Spring Boot, Spring Security and the H2 database driver. After that it works offline.
- No database installation is needed: H2 is an embedded database that runs inside the app.

## Run in NetBeans

1. **File → Open Project…** and select the `CampusCafeWeb` folder (the one that contains `pom.xml`).
2. Right-click the project → **Run**.
3. Wait until the Output window shows `Campus Cafe is running.`
4. Open **http://localhost:8090** in Chrome or Edge. You will see the login page.
5. To stop the app, click the red **Stop** square on the left of the Output window. Stop it before running it again, otherwise port 8090 is already in use.

On the first run the app creates a `data` folder inside the project with the database file (`campuscafe.mv.db`). Accounts and paid orders are kept there, so they are still available after the app restarts. To start again with an empty database, stop the app and delete the `data` folder.

## Run from a terminal (optional)

If Maven is installed: from the `CampusCafeWeb` folder run `mvn spring-boot:run`, then open http://localhost:8090.

## Pages

| Page | Address | What you do there | Pattern shown |
|---|---|---|---|
| Log in / Create account | `/login`, `/register` | Create an account, log in, log out | — |
| 1. New order | `/order` | Enter name, dine-in/takeaway, table, note; choose items and extras; confirm | Builder, Decorator |
| 2. Payment | `/payment` | Pay by cash (amount given) or a simulated test card (approved/declined) | Strategy |
| 3. Orders & screens | `/orders` | See today's orders, click **Next** to move the status; watch the kitchen and customer screens | Observer |
| My orders | `/history` | See your own saved orders and their latest status | Observer (HistoryRecorder) |

## Demo script (about 5 minutes)

1. **Account** — Open http://localhost:8090, click **Create one**, register (for example `sara` / `secret1`), then log in.
2. **Builder** — On *New order*, click **Confirm order** straight away. The red message lists what `build()` found missing.
3. **Builder + Decorator** — Enter "Sara", choose *Dine-in*, table 3, click **Save details**. Click **Choose** next to Coffee, then **+ Extra shot** twice: the price goes 12.00 → 16.00 → 20.00. Click **Add to order**, then **Confirm order**.
4. **Strategy** — On *Payment*, choose Cash and enter 10: payment fails (not enough cash). Enter 50: success with change.
5. **Strategy** — Make a second order (takeaway, tea + extra milk) and pay with **Card → Test card - declined**, then **approved**.
6. **Observer** — On *Orders & screens*, click **Next** on the first order until COMPLETED. The kitchen and customer screens update with different messages.
7. **Order history** — Open **My orders**: both orders are listed with their items, payment method and latest status. Log out with **Log out**.

## Project structure

```
src/main/java/campuscafe/
  CafeApplication.java   starts the web server (Spring Boot)
  menu/                  Decorator: CafeItem, Coffee, Tea, Sandwich, AddOn, ExtraMilk, ExtraShot, Cheese, Menu
  order/                 Builder: OrderBuilder, Order, OrderType, OrderStatus
  payment/               Strategy: PaymentMethod, CashPayment, CardPayment, Checkout, PaymentResult
  notify/                Observer: StatusNotifier, OrderListener, KitchenScreen, CustomerScreen
  history/               HistoryRecorder (third observer), OrderHistoryRepository, OrderRecord
  web/                   CafeStore, OrderController, StatusController, HistoryController,
                         AccountController, SecurityConfig
src/main/resources/
  templates/             login, register, order, payment, orders, history, fragments (Thymeleaf pages)
  static/style.css       page styling (desktop and mobile)
  schema.sql             creates the users, authorities and order_history tables
  application.properties port 8090, H2 database file, English number format
uml/                     PlantUML source (.puml) and PNG preview for each pattern
```

## Where each pattern is

| Pattern | Category | Roles → our classes | Where it runs in the web app |
|---|---|---|---|
| Builder | Creational | Builder = `OrderBuilder`, Product = `Order`, Client = `OrderController` | The draft `OrderBuilder` is kept in the browser session; `confirmOrder()` calls `build()` |
| Decorator | Structural | Component = `CafeItem`, Concrete components = `Coffee`, `Tea`, `Sandwich`, Decorator = `AddOn`, Concrete decorators = `ExtraMilk`, `ExtraShot`, `Cheese` | `OrderController.addAddOn()` → `menu.addAddOn(item, name)` wraps the item |
| Strategy | Behavioral | Strategy = `PaymentMethod`, Concrete strategies = `CashPayment`, `CardPayment`, Context = `Checkout`, Client = `OrderController` | `OrderController.pay()` creates the chosen strategy and calls `checkout.payFor(order)` |
| Observer | Behavioral | Subject = `StatusNotifier`, Concrete subject = `Order`, Observer = `OrderListener`, Concrete observers = `KitchenScreen`, `CustomerScreen`, `HistoryRecorder` | `OrderController.pay()` registers the three listeners; every `order.setStatus(...)` notifies them; `HistoryRecorder` saves the order on PLACED and updates the saved status after that |

## Accounts and order history

- Login, logout and page protection use **Spring Security** (`web/SecurityConfig.java`). Every page except login and register needs a logged-in user.
- Passwords are saved as **BCrypt hashes**, never as plain text. Every account has one ordinary role, `USER`.
- Accounts are stored in the `users` and `authorities` tables, using Spring Security's `JdbcUserDetailsManager`.
- When an order is paid, `HistoryRecorder` saves a copy of it (items, total, payment method, status) in the `order_history` table. The pattern classes themselves are not stored; only this simple record is.
- Order numbers continue after the last saved order when the app restarts. Today's orders and the kitchen/customer screens are kept in memory, so they start empty after a restart; **My orders** keeps the saved history.

## Looking inside the database (H2 Console)

1. Run the app and log in.
2. Open **http://localhost:8090/h2-console**.
3. Set **JDBC URL** to `jdbc:h2:file:./data/campuscafe`, **User Name** to `sa`, leave the password empty, and click **Connect**.
4. Click a table (`USERS`, `AUTHORITIES`, `ORDER_HISTORY`) and **Run** to see its rows. The `PASSWORD` column shows BCrypt hashes, not the real passwords.

## Other details

- Payments are simulated only. No card number is asked for or stored; the card option is a test card that is either approved or declined.
- Saving order details or adding an item clears any previously confirmed payment order. Confirm the updated draft again before paying, including when returning through the New order navigation link.
- Getters and some helper members are left out of the UML diagrams to keep them readable.

## SW 411 Maintenance Team

This version is maintained for the SW 411 course project "Give an Old Project a Second Life" (Section O72).
The original design-pattern code and its authors are listed in the **Team** section above and are not changed.
The maintenance work is described in `docs/`.

| Student Name | Student ID |
|---|---|
| Haneen Abdulrahman Alshuwayqi (team leader) | 445009182 |
| Bushra Mohammad Almughirah | 445009189 |
| Munirah Ahmed Almousa | 445009156 |
| Taif Mohammed Alshehri | 445009713 |
