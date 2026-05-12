# Makeup Product Manager

## Background

The range of makeup products available in stores is extensive, which makes choosing difficult for customers who are not makeup enthusiasts. A typical user is a woman who wants good-quality cosmetics but has no time to research "top-rated" articles or book a makeup artist consultation. She needs a reliable, curated list she can trust.

This application addresses that need by presenting products recommended by professional makeup artists, so any item on the list is already vetted. An admin (the makeup-knowledgeable moderator) maintains the product catalogue; users browse, filter, and save their favourites.

## Rationale

A relational MySQL database suits this domain well: it cleanly separates products, brands, makeup artists, and zones into linked tables, making the data easy to query and extend. Java was chosen for its object-oriented design (classes map naturally to real-world entities such as Product, User, and Admin), strong encapsulation support, and rich Swing GUI toolkit. IntelliJ UI Designer forms accelerate layout work, while JDBC provides straightforward MySQL connectivity.

---

A Java Swing desktop application for browsing, filtering, and managing makeup products. Users can save favourites and build "Full Face" sets (one lip, eye, and face product per set). Admins can add, edit, and delete products.

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17+ |
| GUI | Java Swing (IntelliJ UI Designer — `forms_rt.jar`) |
| Database | MySQL 8.x |
| Connectivity | JDBC (`mysql-connector-j-8.2.0.jar`) |
| IDE | IntelliJ IDEA |

---

## Project Structure

```
CompSciSL/
├── src/IA/
│   ├── ConnectionSettings.java   # DB credentials
│   ├── Window.java               # Base JFrame wrapper
│   ├── Login.java                # Login screen
│   ├── Registration.java         # User/admin registration
│   ├── Main.java                 # User product browser
│   ├── EditMain.java             # Admin product manager
│   ├── FullFace.java             # Full Face set builder
│   ├── Person.java / User.java / Admin.java
│   ├── Product.java / Face.java / Lips.java / Eyes.java
│   ├── TextAreaRenderer.java     # Wrapping cell renderer for descriptions
│   └── Test.java                 # Application entry point
├── database/
│   └── schema.sql                # Full DB schema + seed data
├── lib/
│   └── mysql-connector-j-8.2.0.jar
└── README.md
```

---

## Database Schema

Six tables in the `IA` database:

- **table_zone** — product zones: Lips, Eyes, Face
- **table_type** — product types (Mascara, Lipstick, Foundation, etc.)
- **table_mua** — makeup artists
- **table_brand** — brands
- **Product** — products with name, description, price, and foreign keys to the four lookup tables
- **Person** — users and admins; stores comma-separated favourite product IDs in `p_fav`
- **FullFace** — Full Face sets; each set is three rows (one per zone) linked by `name_ff` + `user_id`

---

## Prerequisites

- Java 17 or later
- MySQL 8.x running locally on port 3306
- IntelliJ IDEA (Community or Ultimate)
- `forms_rt.jar` — ships with IntelliJ IDEA at `<IntelliJ>/Contents/lib/forms_rt.jar`

---

## Setup

### 1. Clone the repository

```bash
git clone <repo-url>
cd CompSciSL
```

### 2. Load the database

```bash
/usr/local/mysql/bin/mysql -u root -p < database/schema.sql
```

This drops and recreates the `IA` database, creates all tables, and inserts seed data including a default admin account (`admin` / `admin123`).

### 3. Set your database credentials

Open `src/IA/ConnectionSettings.java` and update:

```java
public final String url = "jdbc:mysql://localhost:3306/IA?serverTimezone=UTC";
public final String user = "root";
public final String pwd  = "your_password_here";
```

### 4. Configure IntelliJ

1. Open the project in IntelliJ IDEA.
2. Go to **File → Project Structure → Modules → Dependencies**.
3. Add the following JARs as module libraries if not already present:
   - `lib/mysql-connector-j-8.2.0.jar`
   - `<IntelliJ install path>/Contents/lib/forms_rt.jar`
4. Set the run configuration main class to `IA.Test`.

### 5. Run

Run `Test.java` — it opens the Login window.

---

## Features

### User
- Register and log in as a User
- Browse all products in a filterable, sortable table
- Filter by zone (Lips / Eyes / Face) and maximum price
- Sort by price ascending or descending
- Add and remove products from personal favourites
- Open the Full Face window to create and delete named sets (one lip + one eye + one face product)

### Admin
- Log in as an Admin
- View all products in the Edit Main window
- Add new products (name, description, price, type, MUA, brand, zone)
- Edit existing products
- Delete products

---

## Default Accounts

| Role | Login | Password |
|---|---|---|
| Admin | `admin` | `admin123` |

New user accounts can be created from the Login screen via the Register button.
