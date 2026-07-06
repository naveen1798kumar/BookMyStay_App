# 🏨 BookMyStay - Hotel Booking Management System

A console-based **Hotel Booking Management System** developed in **Core Java** as part of the Java RFP program. The application simulates a real-world hotel reservation system using object-oriented programming principles and Java Collections Framework.

---

## 📌 Project Overview

BookMyStay allows guests to search available rooms, submit booking requests, confirm reservations, allocate rooms, select add-on services, and maintain booking history. The project is implemented incrementally through multiple use cases to demonstrate Java fundamentals, data structures, and software design principles.

---

## 🚀 Features

### ✅ Use Case 1 – Room Inventory Management
- Manage room inventory
- Store room prices
- Update room availability
- Display room details

### ✅ Use Case 2 – Room Search
- Search available rooms
- Display room amenities
- Check room availability

### ✅ Use Case 3 – Booking Request (FIFO)
- Accept booking requests
- Process requests using Queue (FIFO)

### ✅ Use Case 4 – Reservation Confirmation
- Confirm reservations
- Generate unique room IDs
- Allocate rooms
- Prevent duplicate room allocation
- Update room inventory

### ✅ Use Case 5 – Add-On Services
- Breakfast
- Spa
- Airport Pickup
- Laundry
- Calculate additional service costs

### ✅ Use Case 6 – Booking History & Reporting
- Store booking history
- Display booking history
- Generate booking reports

---

## 🛠 Technologies Used

- Java
- Java Collections Framework
- Object-Oriented Programming (OOP)
- Maven
- Git
- GitHub

---

## 📂 Project Structure

```text
BookMyStay
│
├── model
│   ├── Reservation.java
│   ├── Room.java
│   └── Service.java
│
├── repository
│   └── HotelRepository.java
│
├── service
│   ├── AddOnService.java
│   ├── BookingService.java
│   ├── InventoryService.java
│   └── SearchService.java
│
├── util
│   └── RoomIdGenerator.java
│
└── Main.java
```

---

## 📚 Java Concepts Covered

- Classes & Objects
- Constructors
- Encapsulation
- Method Overloading
- Collections Framework
- HashMap
- HashSet
- Queue
- LinkedList
- List
- Object Composition
- Separation of Concerns

---

## 📊 Data Structures Used

| Data Structure | Purpose |
|---------------|---------|
| HashMap | Room inventory management |
| Queue (LinkedList) | Booking request processing |
| HashSet | Prevent duplicate room allocation |
| List | Booking history & add-on services |
| Map<String, List<Service>> | Reservation service mapping |

---

## ▶️ How to Run

1. Clone the repository

```bash
git clone <repository-url>
```

2. Open the project in IntelliJ IDEA.

3. Build the Maven project.

4. Run `Main.java`.

---

## 📈 Future Improvements

- Menu-driven console application
- File persistence
- JDBC integration
- Spring Boot REST API
- MySQL database
- Authentication & Authorization
- JUnit testing

---

## 👨‍💻 Author

Developed as part of the Java RFP learning program to practice Core Java, OOP concepts, Java Collections, and software design using a real-world hotel booking system.