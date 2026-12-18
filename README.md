# Bank Management REST API

A backend banking system built with **Java, Spring Boot, Spring Data JPA, and MySQL**. It supports account lifecycle management, deposits, overdraft-protected withdrawals, atomic peer-to-peer fund transfers, and transaction history tracking.

## Tech Stack

- **Language:** Java
- **Framework:** Spring Boot (Spring Web, Spring Data JPA, Jakarta Validation)
- **Database:** MySQL
- **Build Tool & Testing:** Maven, Postman

## Key Features

- **Account Management (CRUD):** Create, view, update holder name, and safely close zero-balance accounts.
- **Banking Operations:** Deposit funds, withdraw with balance verification, and execute atomic transfers using `@Transactional`.
- **Transaction Audit Log:** Automatically records `DEPOSIT`, `WITHDRAW`, `TRANSFER_IN`, and `TRANSFER_OUT` events with timestamps.
- **Input Validation:** Prevents negative balances, blank holder names, and invalid transfer amounts.

## API Endpoints

| Method   | Endpoint                                        | Description                              |
| :------- | :---------------------------------------------- | :--------------------------------------- |
| `POST`   | `/accounts`                                     | Create a new bank account                |
| `GET`    | `/accounts`                                     | Retrieve all bank accounts               |
| `GET`    | `/accounts/{id}`                                | Retrieve a single account by ID          |
| `PUT`    | `/accounts/{id}`                                | Update account holder's name             |
| `DELETE` | `/accounts/{id}`                                | Close an account (requires `0` balance)  |
| `POST`   | `/accounts/{id}/deposit?amount=500`             | Deposit money into an account            |
| `POST`   | `/accounts/{id}/withdraw?amount=200`            | Withdraw money from an account           |
| `POST`   | `/accounts/transfer?fromId=1&toId=2&amount=100` | Transfer funds between two accounts      |
| `GET`    | `/accounts/{id}/transactions`                   | View transaction history for one account |
| `GET`    | `/accounts/transactions`                        | View all recorded transactions           |

## How to Run Locally

1. Clone the repository:
   ```bash
   git clone https://github.com
   ```
2. Create a MySQL database named `bank_db`.
3. Set your MySQL password as an environment variable named `DB_PASSWORD`.
4. Run the application:
   ```bash
   ./mvnw spring-boot:run
   ```
