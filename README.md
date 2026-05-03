<div align="center">

# 🚆 Train Ticket Booking System

**A command-line Train Ticket Booking System built with Java, Gradle, and JSON-based persistence.**

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-02303A?style=for-the-badge&logo=gradle&logoColor=white)
![Jackson](https://img.shields.io/badge/Jackson-JSON-brightgreen?style=for-the-badge)
![BCrypt](https://img.shields.io/badge/BCrypt-Security-blue?style=for-the-badge)

</div>

---

## 📌 Overview

This project simulates core backend functionalities of a train booking platform - entirely from the command line. No database, no frameworks. Just clean Java with file-based persistence.

---

## ✨ Features

| Feature | Description |
|---|---|
| 🔐 **Authentication** | Secure signup & login using BCrypt password hashing |
| 🔎 **Train Search** | Search trains between any source and destination |
| 💺 **Seat Availability** | Visual matrix view of available and booked seats |
| 🎟️ **Booking** | Real-time seat booking with instant updates |
| ❌ **Cancellation** | Cancel existing bookings with ease |
| 📂 **Persistence** | JSON file-based storage - no database required |
| 🔁 **Data Consistency** | All data persists across application restarts |

---

## 🧱 Tech Stack

- **Java** - Core Java with OOP principles
- **Gradle** - Build & dependency management
- **Jackson** - JSON serialization/deserialization
- **BCrypt** - Secure password hashing

---

## 📁 Project Structure

```
ticket-booking/
│
├── entities/
│   ├── User.java
│   ├── Train.java
│   └── Ticket.java
│
├── service/
│   ├── TrainService.java
│   └── UserBookingService.java
│
├── util/
│   └── UserServiceUtil.java
│
├── localDb/
│   ├── users.json
│   └── trains.json
│
└── App.java
```

---

## 🚀 Getting Started

### Prerequisites

- Java 25 or higher
- Gradle installed (or use the Gradle wrapper)

### 1. Clone the Repository

```bash
git clone <your-repo-url>
cd <repo-folder>
```

### 2. Run the Application

```bash
./gradlew run
```

---

## 🧪 Sample Usage Flow

```
1. Sign Up / Login
2. Search trains  →  e.g., bangalore → delhi
3. Select a train from results
4. View seat availability matrix
5. Book a seat  →  enter (row, column)
6. Fetch your bookings
7. Restart app  →  all data persists ✅
```

---

## ⚠️ Notes

- Station names must be entered in **lowercase**
- Seat matrix values:
  - `0` → Available
  - `1` → Booked
- JSON files (`users.json`, `trains.json`) act as the local database

---

## 🔮 Future Improvements

- [ ] REST API layer using Spring Boot
- [ ] Database integration (MySQL / PostgreSQL)
- [ ] Concurrency handling with seat locking
- [ ] Web or Mobile UI
- [ ] Payment simulation

---

## 💼 Project Highlights

- Developed a **CLI-based Train Ticket Booking System** using Java, implementing user authentication, train search, seat booking, and ticket management with JSON-based persistence.
- Designed a **modular service-layer architecture** with clear separation of concerns across User, Train, and Ticket entities, ensuring data consistency using file-based storage with Jackson.
- Implemented **secure authentication** using BCrypt hashing and handled edge cases including seat availability validation and input error handling.

---

<div align="center">

Made with ☕ and Java

</div>
