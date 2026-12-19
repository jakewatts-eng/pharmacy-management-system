# Pharmacy Management System

A desktop application that runs the day-to-day work of a community pharmacy: customers, prescriptions, dispensing, stock and staff. Each staff role logs in to its own dashboard with only the tools that role needs.

Built in Java (Swing) with a Microsoft Access database, as my Grade 12 IT Practical Assessment Task (PAT) in 2026.

![Manager dashboard](docs/screenshots/manager-dashboard.png)

## How this was built

This is my Grade 12 Information Technology Practical Assessment Task. The design and the majority of the code are my own work. I used an AI assistant in places to speed things up, mostly for repetitive code and for working out why something would not compile, and I can explain how every part of the system works.

## What it does

The system follows a prescription from the counter to the shelf:

1. A **Pharmacy Assistant** captures the customer and the prescription, then submits it for review.
2. A **Pharmacist** reviews it. The system automatically flags any item the customer is allergic to or that is out of stock, and the pharmacist dispenses or rejects the prescription. Every outcome is logged.
3. A **Stock Clerk** watches inventory, sees which medicines have fallen below their reorder level, and places and receives stock orders.
4. A **Manager** oversees everything: staff accounts, all prescriptions, the dispensing log and stock orders.

| Role | Main features |
| --- | --- |
| Pharmacy Assistant | Add customers, create prescriptions, look up stock, submit for review |
| Pharmacist | Review and dispense or reject prescriptions, manage customers, view dispensing history |
| Stock Clerk | Inventory with reorder alerts, add medicines, create and receive stock orders |
| Manager | Manage staff, view all prescriptions, dispensing logs and stock orders |

Input is validated on every form (names, phone numbers, quantities, prices, dates and password strength), with inline messages next to each field.

## Screenshots

| Login | Pharmacist |
| --- | --- |
| ![Login](docs/screenshots/login.png) | ![Pharmacist dashboard](docs/screenshots/pharmacist-dashboard.png) |
| **Stock Clerk** | **Pharmacy Assistant** |
| ![Stock clerk dashboard](docs/screenshots/stock-clerk-dashboard.png) | ![Assistant dashboard](docs/screenshots/assistant-dashboard.png) |

## How it's built

- **Language / UI:** Java 17+, Swing (GUI designed in NetBeans)
- **Database:** Microsoft Access (`database/PharmacyDB.accdb`), accessed with JDBC through [UCanAccess](https://ucanaccess.sourceforge.net/), so no Access install is needed
- **Date pickers:** JCalendar

The code is split into layers:

```
src/
├── main/       Entry point: checks the database, then opens the login screen
├── frontend/   Swing screens: login, one dashboard per role, and pop-up forms
├── backend/    Model classes (Customer, Medicine, Prescription, ...) and a
│               Manager class per table that handles all SQL for that table
└── util/       InputValidator: reusable validation for every form
```

All database access uses `PreparedStatement`s, which protects against SQL injection.

### Database

Seven related tables: Customers, Staff, Medicines, Prescriptions, PrescriptionItems, DispensingLogs and StockOrders.

![Database relationships](docs/database-relationships.png)

All data in the database is fictional sample data.

## Running it

You need a **JDK, version 17 or newer**. All libraries are included in `lib/`.

**Option 1: NetBeans.** Open the project folder with *File → Open Project*, then press Run.

**Option 2: Command line.** From the project folder:

```sh
./run.sh        # macOS / Linux
run.bat         # Windows
```

Always run from the project folder, so the app can find `database/PharmacyDB.accdb`.

### Demo logins

| Role | Username | Password |
| --- | --- | --- |
| Manager | `nsithole` | `Manage@321` |
| Pharmacist | `pnaidoo` | `Pharm@123` |
| Pharmacy Assistant | `kmolefe` | `Assist!789` |
| Stock Clerk | `rbotha` | `Stock#567` |

## What I'd improve next

- **Hash passwords** (e.g. with bcrypt) instead of storing them as plain text
- **Move to a server database** such as PostgreSQL, so several tills can use it at once
- **Add automated tests** for the backend Manager classes
- **Reuse database connections** instead of opening a new one for every query

## Author

**Jake Watts** · [GitHub](https://github.com/jakewatts-eng)

## Copyright

© 2026 Jake Watts. All rights reserved. This code is shared to showcase my work. It may not be copied, modified or reused without my permission.
