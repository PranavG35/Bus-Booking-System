# Bus-Booking-System
A console-based Bus Booking System in Java with modules for Driver, Bus, Manager, and Passenger. Managers and passengers can create accounts and log in. Passengers can view available buses, book tickets, and access ticket details, providing a simple and efficient booking experience.
# LAL PARI Bus Booking System (Java Console Application)

The **LAL PARI Bus Booking System** is a console-based application built using Core Java.  
It allows **Managers** and **Passengers** to create accounts, log in, and perform various bus booking operations.  
This project demonstrates Object-Oriented Programming concepts, class relationships, seat management, and booking logic.


## 🚀 Features

### 🧑‍💼 Manager Module
- Manager can **create an account** (only one manager allowed).
- Manager can **log in** using contact + password.
- Manager functionalities:
  - View **all issued tickets** (passenger info)
  - View bus details
  - View driver details


### 🧑‍🤝‍🧑 Passenger Module
Passengers can:
- Create an account  
- Log in using contact + password  
- Book a seat  
- View their ticket details  
- View seat layout  
- Get suggested email IDs if email already exists  
- Cancel ticket (feature placeholder)  
- History (coming soon)


## 🚌 Bus & Booking System

### Bus Includes:
- **Bus number**, **location**, **arrival time**
- **Driver details** (name, license, contact, address)
- **Manager** (assigned after manager account creation)
- **Seat matrix: 10 rows × 4 columns (40 seats)**  
  - Seats are labeled like A1, A2, B1, B2…  
  - Booked seats are replaced with “-”
- **Passenger list** stored internally


## 🧱 Class Structure
### **Address**
Stores area, city, state, and pincode.

### **lDriver**
Stores driver name, license, contact, and predefined address.

### **Manager**
Stores manager name, contact, and password.

### **Passenger**
Stores name, email, password, contact, age, gender, seat number, and ticket price.

### **Bus**
- Manages driver, manager, passengers, and seats.
- Handles seat allocation and booking.

### **Application**
Controls the entire flow:
- Launch menu  
- Login handling  
- Account creation  
- Booking, seat viewing, ticket viewing  
- Manager dashboard

### **LalPariDriver (main class)**
Starts the application.

## 📂 Project Structure

