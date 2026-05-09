# Meesho Inventory Reservation System

## Overview

This project is a simple low-level design (LLD) implementation of an inventory reservation and order confirmation system inspired by e-commerce platforms like Meesho.

The system handles:

* Product inventory management
* Temporary inventory reservation during order creation
* Order confirmation flow
* Automatic inventory release on timeout
* Concurrent order handling using multithreading

The project is implemented in Java using in-memory storage and thread-safe synchronization.

---

# Tech Stack

* Java
* ConcurrentHashMap
* ScheduledExecutorService
* Multithreading
* Object-Oriented Design

---

# Project Structure

```text
src/
 ├── enums/
 │    └── OrderStatus.java
 │
 ├── exceptions/
 │    └── InsufficientInventoryException.java
 │
 ├── models/
 │    ├── Order.java
 │    ├── OrderItem.java
 │    ├── Product.java
 │    └── User.java
 │
 ├── repository/
 │    └── InventoryRepository.java
 │
 ├── service/
 │    └── InventoryService.java
 │
 └── Main.java
```

---

# Features

## 1. Product Creation

Products can be added with:

* Product ID
* Product Name
* Initial Inventory Count

Example:

```java
service.createProduct("p1", "iPhone", 5);
```

---

## 2. Inventory Reservation

When an order is created:

* Inventory is validated
* Available inventory is reduced
* Reserved inventory is increased
* Inventory gets locked temporarily

Example:

```java
Map<String, Integer> items = new HashMap<>();
items.put("p1", 2);

String orderId = service.createOrder(items);
```

---

## 3. Order Confirmation

When the order is confirmed:

* Reserved inventory is finalized
* Reservation lock is removed
* Order is marked confirmed

Example:

```java
service.confirmOrder(orderId);
```

---

## 4. Automatic Timeout Handling

If the order is not confirmed within 10 seconds:

* Reserved inventory is released
* Available inventory is restored
* Expired order is removed

Implemented using:

```java
ScheduledExecutorService
```

---

## 5. Concurrent Order Handling

The system supports multiple threads placing orders simultaneously.

Thread safety is maintained using:

* synchronized methods
* ConcurrentHashMap

Concurrency testing is already added in `Main.java`.

---

# Core Workflow

```text
Create Product
      ↓
Create Order
      ↓
Reserve Inventory
      ↓
Confirm Order ?
   /          \
Yes            No
 |              |
Finalize      Timeout
Inventory     Release Inventory
```

---

# Important Classes

## Product

Represents inventory information.

Fields:

* productId
* name
* available
* reserved

---

## Order

Represents customer order information.

Fields:

* orderId
* items
* createdAt
* confirmed

---

## InventoryRepository

Acts as an in-memory database.

Uses:

```java
ConcurrentHashMap
```

Stores:

* Products
* Orders

---

## InventoryService

Main business logic layer.

Responsibilities:

* Create products
* Validate inventory
* Reserve stock
* Confirm orders
* Release expired orders
* Handle concurrency

---

# Exception Handling

Custom exception added:

```java
InsufficientInventoryException
```

Thrown when requested quantity exceeds available inventory.

---

# How to Run

## Compile

```bash
javac src/**/*.java src/*.java
```

## Run

```bash
java -cp src Main
```

---

# Sample Output

```text
Initial Inventory : 5
Order created : <order-id>
Inventory after reservation : 3
Order Confirmed : <order-id>
Inventory after confirmation : 3
Order expired and released : <order-id>
Final Inventory : 1
```

---

# Concepts Demonstrated

This project demonstrates:

* Low Level Design (LLD)
* Inventory reservation systems
* Thread safety
* Synchronization
* Concurrent programming
* Timeout handling
* In-memory repositories
* Service-repository architecture

---

# Possible Improvements

Future enhancements that can be added:

* Persistent database support
* REST APIs using Spring Boot
* Distributed inventory locking
* Order status management
* User management
* Payment workflow
* Retry mechanisms
* Kafka/RabbitMQ event processing
* Redis-based reservation system
* Unit and integration tests

---

# Interview Discussion Points

This project is useful for discussing:

* How inventory reservation works in e-commerce systems
* Race conditions during concurrent ordering
* Inventory consistency
* Timeout-based rollback
* Multithreading design
* Synchronization tradeoffs
* Scalability concerns

---

# Design Decisions

## Why synchronized?

Used to avoid race conditions while:

* reserving inventory
* confirming orders
* releasing inventory

---

## Why ConcurrentHashMap?

Allows thread-safe concurrent access to:

* product inventory
* order storage

---

## Why ScheduledExecutorService?

Used to:

* automatically expire unconfirmed orders
* release reserved inventory after timeout

---

# Current Limitations

* In-memory storage only
* No persistence layer
* No distributed locking
* No API layer
* Single JVM support
* No payment handling
* No unit tests

---

# Author Notes

This project focuses on the core backend logic of an inventory reservation system and is designed primarily for:

* LLD interview preparation
* Concurrency understanding
* Backend system design practice
* E-commerce workflow simulation
