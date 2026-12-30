# Food-Ordering-System
# Straw Hat Baratie

A desktop food ordering app built with Java Swing.

## Features

- Create an account and log in
- Save your delivery address and contact number
- Browse pizza, burgers, hot dogs and french fries
- Search for food or view all items
- Add food to your order and see the total price
- Check out and view your order details

## Built With

- Java (JDK 20)
- Java Swing
- Apache Ant (NetBeans project)
- Text files for storage

## Getting Started

### Requirements

- JDK 20 or newer
- Apache NetBeans

### Run the App

1. Download or clone this repository.
2. In NetBeans, choose **File > Open Project** and select the project folder.
3. Press **F6** (Run Project). The login screen opens.
4. Click **Create account**, then log in.

A username needs 3 to 20 letters, numbers or underscores. A password needs at least 4 characters.

## Project Structure

| Path | Contents |
| --- | --- |
| `src/Code/` | Food, order and user account classes |
| `src/gui/` | Application screens |
| `src/gui/img/` | Images |
| `nbproject/` | NetBeans settings |
| `build.xml` | Ant build file |

## Data Files

| File | Purpose |
| --- | --- |
| `users.txt` | Accounts with salted, hashed passwords (created when you register) |
| `People.txt` | Delivery details |
| `Invoice.txt` | Current order |
| `Inventory.txt` | Food list |

## Limitations

- Checkout only shows a confirmation message; there is no payment.
- Data is stored in local text files, not a database.
