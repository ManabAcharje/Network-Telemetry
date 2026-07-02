# 🚀 Network Telemetry Dashboard

> A real-time network telemetry monitoring platform built with **Spring Boot**, **React**, **TypeScript**, and **WebSockets (STOMP)**. The application simulates network devices and streams live telemetry data to connected clients in real time without polling.

![Java](https://img.shields.io/badge/Java-23-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen)
![React](https://img.shields.io/badge/React-19-61DAFB)
![TypeScript](https://img.shields.io/badge/TypeScript-5-3178C6)
![WebSocket](https://img.shields.io/badge/WebSocket-STOMP-success)
![License](https://img.shields.io/badge/License-MIT-yellow)

---

# 📖 Overview

Modern network monitoring systems require continuous telemetry updates from multiple devices while maintaining low latency and efficient resource utilization.

This project demonstrates a scalable real-time telemetry architecture where simulated network devices periodically generate performance metrics. The backend broadcasts these updates over WebSockets using STOMP, allowing connected clients to receive live telemetry instantly without polling.

The project is designed to demonstrate full-stack development, real-time communication, concurrent programming, and scalable backend architecture.

---

# ✨ Features

- 🚀 Real-time telemetry streaming using WebSockets (STOMP)
- 📡 Spring Boot backend
- ⚛️ React + TypeScript frontend
- 📊 Live telemetry updates without polling
- 🌐 REST APIs for device information
- 🔄 Scheduled telemetry generation every second
- 🧠 Thread-safe in-memory telemetry storage
- 🏗️ Modular and scalable architecture
- 🔌 WebSocket broadcasting to multiple connected clients

---

# 🛠️ Tech Stack

## Backend

- Java 23
- Spring Boot
- Spring Web
- Spring WebSocket
- STOMP Messaging
- Spring Scheduling
- Maven
- Lombok

## Frontend

- React
- TypeScript
- Vite
- STOMP.js
- SockJS

---

# 🏗️ System Architecture

```
                        +----------------------+
                        |  Telemetry Generator |
                        |  (@Scheduled Task)   |
                        +----------+-----------+
                                   |
                          Generates Every Second
                                   |
                                   v
                 +----------------------------------+
                 | ConcurrentHashMap<String,Telemetry> |
                 +----------------+-----------------+
                                  |
                    +-------------+--------------+
                    |                            |
                    |                            |
               REST API                    WebSocket
                    |                            |
                    |                            |
                    v                            v
             HTTP Clients                React Dashboard
                                   (Real-Time Updates)
```

---

# 📂 Project Structure

```
Network-Telemetry/
│
├── backend/
│
│   ├── src/
│   │
│   ├── controller/
│   │      DeviceController
│   │      TelemetryController
│   │
│   ├── service/
│   │      DeviceService
│   │      TelemetryService
│   │
│   ├── model/
│   │      Device
│   │      Telemetry
│   │
│   ├── config/
│   │      WebSocketConfig
│   │
│   └── BackendApplication
│
└── frontend/
    │
    ├── components/
    ├── hooks/
    ├── pages/
    ├── services/
    ├── types/
    ├── App.tsx
    └── main.tsx
```

---

# 📡 REST APIs

## Get All Devices

```
GET /api/devices
```

### Sample Response

```json
[
  {
    "deviceId": "RTR-001",
    "hostname": "Router-Delhi",
    "ipAddress": "10.0.0.1",
    "status": "ONLINE"
  }
]
```

---

## Get Latest Telemetry

```
GET /api/telemetry
```

Returns the latest telemetry snapshot for all simulated devices.

---

# 🔌 WebSocket

### Endpoint

```
ws://localhost:8080/ws
```

### Topic

```
/topic/telemetry
```

The backend broadcasts fresh telemetry every second to all connected clients.

---

# 🚀 Getting Started

## Clone Repository

```bash
git clone https://github.com/<your-username>/Network-Telemetry.git

cd Network-Telemetry
```

---

## Backend

```bash
cd backend

mvn clean install

mvn spring-boot:run
```

Backend runs on:

```
http://localhost:8080
```

---

## Frontend

```bash
cd frontend

npm install

npm run dev
```

Frontend runs on:

```
http://localhost:5173
```

---

# 📈 Current Functionality

- Simulates multiple network devices
- Generates telemetry every second
- Stores latest telemetry in memory
- Broadcasts updates using WebSockets
- Frontend receives updates in real time
- Zero polling architecture

---

# 🗺️ Roadmap

## Backend

- [x] Spring Boot project
- [x] REST APIs
- [x] Device model
- [x] Telemetry model
- [x] Scheduled telemetry generation
- [x] STOMP WebSocket server
- [x] Real-time broadcasting
- [ ] PostgreSQL integration
- [ ] Historical telemetry
- [ ] Spring Security + JWT
- [ ] Alert engine

---

## Frontend

- [x] React + TypeScript
- [x] WebSocket integration
- [x] Live telemetry updates
- [ ] Dashboard UI
- [ ] Device cards
- [ ] Live charts
- [ ] Device search
- [ ] Alerts
- [ ] Dark mode
- [ ] Network topology visualization

---

# 🎯 Learning Outcomes

This project demonstrates practical experience with:

- Spring Boot
- REST API Development
- WebSockets
- STOMP Messaging
- Concurrent Programming
- Scheduled Tasks
- React
- TypeScript
- Real-Time Application Architecture
- Full-Stack Development

---

# 💡 Development Approach

This project was independently designed and implemented as a full-stack learning project. AI-assisted development tools were used selectively to accelerate UI scaffolding, code suggestions, and debugging, while the overall architecture, backend implementation, system integration, and technical decisions were designed, implemented, and validated manually.

---

# 📸 Screenshots

Screenshots and demo GIFs will be added after the dashboard UI is completed.

---

# 👨‍💻 Author

**Manav Acharjee**

- GitHub: https://github.com/<your-github-username>
- LinkedIn: https://linkedin.com/in/<your-linkedin-profile>

---

# 📄 License

This project is licensed under the MIT License.

---

## ⭐ If you found this project interesting, consider giving it a star on GitHub!