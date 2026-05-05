# 🚀 EventStream – Real-Time Event Feed System

EventStream is a **real-time, multi-user event streaming system** that delivers events to connected clients with low latency using WebSockets.
It supports **filtering, persistence, and reconnection handling**, ensuring reliable event delivery.

---

## 🧠 Overview

This application simulates a real-world event-driven system where multiple sources generate events, and clients receive **live updates** based on their subscriptions.

---

## ⚙️ Tech Stack

### Backend

* Java 17
* Spring Boot
* Spring WebSocket (STOMP over SockJS)
* Spring Data JPA
* PostgreSQL

### Frontend

* React (Hooks)
* SockJS + STOMP
* Axios

### DevOps

* Docker
* Docker Compose

---

## ✨ Features

### 🔹 Event Ingestion

* REST API to create events
* Automatic timestamp generation
* Scheduled event generator for simulation

### 🔹 Real-Time Delivery

* WebSocket-based communication (no polling)
* Broadcast events to multiple connected clients
* Low-latency updates

### 🔹 Subscription & Filtering

* Filter events by:

  * Event Type (INFO, WARN, ERROR)
  * Source (AUTH_SERVICE, PAYMENT_SERVICE, ORDER_SERVICE)

### 🔹 Event Persistence

* Events stored in PostgreSQL
* Retrieve recent events on reconnect

### 🔹 Reconnection Handling

* Auto WebSocket reconnection
* Fetch missed events via `/events/recent`

### 🔹 Ordering & Consistency

* Events ordered by timestamp
* Avoid duplicate display on frontend

### 🔹 Rate Handling

* Limits number of events displayed (max 100)
* Handles continuous event generation

### 🔹 Multi-Client Support

* Multiple clients can connect simultaneously
* Independent filtering per client

---

## 🏗️ System Architecture

* Backend publishes events via WebSocket (`/topic/events`)
* Frontend subscribes and renders live feed
* PostgreSQL stores event history
* Docker Compose manages all services

---

## 📡 API Endpoints

### ➤ Create Event

```http
POST /api/events
```

**Request Body:**

```json
{
  "type": "INFO",
  "source": "AUTH_SERVICE",
  "payload": "User logged in"
}
```

---

### ➤ Get Recent Events

```http
GET /api/events/recent
```

---

### ➤ Filter Events

```http
GET /api/events/filter?type=INFO&source=AUTH_SERVICE
```

---

## 🔌 WebSocket Details

* Endpoint:

```
/ws
```

* Subscribe to:

```
/topic/events
```

---

## 🐳 Running with Docker (Recommended)

### Step 1: Clone the repository

```bash
git clone <your-repo-url>
cd eventstream
```

---

### Step 2: Run the application

```bash
docker-compose up --build
```

---

### Step 3: Access the application

* Frontend → http://localhost:3000
* Backend → http://localhost:8080

---

## 🛠️ Running Locally (Without Docker)

### Backend

```bash
cd backend
./mvnw spring-boot:run
```

### Frontend

```bash
cd frontend
npm install
npm start
```

---

## 🧪 Testing the Application

1. Open frontend in browser
2. Watch live events appear automatically
3. Apply filters (type/source)
4. Stop backend and restart → verify reconnection
5. Verify recent events are reloaded

---

## 📸 Screenshots

*Add screenshots of your UI here (optional but recommended)*

---

## 🚀 Future Improvements

* Add authentication (JWT)
* Use Kafka/RabbitMQ for event streaming
* Pagination for historical events
* Deploy to cloud (AWS/GCP)

---

## 👨‍💻 Author

**Rohit Parate**

---

## 📌 Notes

* This project demonstrates **real-time system design principles**
* Built with focus on **scalability, reliability, and clean architecture**
