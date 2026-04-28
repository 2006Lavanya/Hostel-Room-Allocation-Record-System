# Hostel Management System
### Spring Boot + Maven + SQLite + JPA + REST API + HTML

---

## 🚀 How to Run

### Prerequisites
- Java 17+
- Maven 3.8+

### Steps
```bash
cd hostel-management
mvn spring-boot:run
```

Open your browser at: **http://localhost:8080**

**Default Login:** `admin` / `admin123`

---

## 🛠️ Tech Stack

| Layer        | Technology                          |
|--------------|-------------------------------------|
| Framework    | Spring Boot 3.2                     |
| Build Tool   | Maven                               |
| Database     | SQLite (file: `hostel_management.db`)|
| ORM          | Spring Data JPA + Hibernate         |
| REST API     | Spring Web (REST Controllers)       |
| Frontend     | HTML + CSS + Vanilla JS (Thymeleaf) |
| Validation   | Jakarta Bean Validation             |
| Exceptions   | Custom Global Exception Handler     |

---

## 📁 Project Structure

```
hostel-management/
├── pom.xml
└── src/main/
    ├── java/com/hostel/
    │   ├── HostelManagementApplication.java   ← Main entry point
    │   ├── config/
    │   │   └── DataInitializer.java           ← Seeds default admin + 40 rooms
    │   ├── model/
    │   │   ├── Admin.java
    │   │   ├── Student.java
    │   │   ├── Room.java
    │   │   ├── Allocation.java
    │   │   └── Fee.java
    │   ├── repository/                        ← JPA Repositories
    │   ├── service/                           ← Business Logic
    │   ├── controller/                        ← REST + Web Controllers
    │   └── exception/                         ← Custom Exceptions + Global Handler
    └── resources/
        ├── application.properties             ← SQLite config
        ├── templates/                         ← HTML pages
        └── static/css & js                   ← Shared styles & utilities
```

---

## 🌐 REST API Endpoints

### Admins
| Method | URL                              | Description               |
|--------|----------------------------------|---------------------------|
| POST   | /api/admins/login                | Login (authenticate)      |
| GET    | /api/admins                      | Get all admins            |
| POST   | /api/admins                      | Add new admin             |
| PUT    | /api/admins/{id}                 | Update admin              |
| PUT    | /api/admins/{id}/change-password | Change own password       |
| PUT    | /api/admins/force-password       | Super Admin: force change |
| PUT    | /api/admins/{id}/toggle          | Toggle active/inactive    |
| DELETE | /api/admins/{id}                 | Delete admin              |

### Students
| Method | URL                              | Description               |
|--------|----------------------------------|---------------------------|
| GET    | /api/students                    | Get all students          |
| GET    | /api/students/{id}               | Get student by ID         |
| GET    | /api/students/search?keyword=... | Search students           |
| POST   | /api/students                    | Add student               |
| PUT    | /api/students/{id}               | Update student            |
| DELETE | /api/students/{id}               | Delete student            |

### Rooms
| Method | URL                              | Description               |
|--------|----------------------------------|---------------------------|
| GET    | /api/rooms                       | All rooms                 |
| GET    | /api/rooms/available             | Available rooms           |
| GET    | /api/rooms/block/{block}         | Rooms by block            |
| GET    | /api/rooms/floor/{floor}         | Rooms by floor            |
| PUT    | /api/rooms/{no}/status           | Update room status        |

### Allocations
| Method | URL                              | Description               |
|--------|----------------------------------|---------------------------|
| POST   | /api/allocations                 | Allocate room             |
| PUT    | /api/allocations/vacate/{sid}    | Vacate room               |
| GET    | /api/allocations/active          | Active allocations        |
| GET    | /api/allocations/student/{id}    | Student history           |
| PUT    | /api/allocations/payment/{sid}   | Record fee payment        |
| GET    | /api/allocations/fees/{sid}      | Fee details               |
| POST   | /api/allocations/waiting/{sid}   | Add to waiting list       |
| POST   | /api/allocations/waiting/process-next | Process next in queue |
| DELETE | /api/allocations/waiting/clear   | Clear waiting list        |

### Reports
| Method | URL                              | Description               |
|--------|----------------------------------|---------------------------|
| GET    | /api/reports/statistics          | General statistics        |
| GET    | /api/reports/financial           | Financial summary         |
| GET    | /api/reports/departments         | Department distribution   |
| GET    | /api/reports/blocks              | Block distribution        |
| GET    | /api/reports/full                | Complete report           |

---

## ✅ All Original Features Preserved

- ✅ Admin login with 3-attempt lockout
- ✅ Default Super Admin: `admin` / `admin123`
- ✅ Student CRUD + search (by ID, Name, Department)
- ✅ 40 default rooms (Block A: 101–120, Block B: 201–220)
- ✅ Room allocation + availability check
- ✅ Waiting list (Queue / FIFO) + process next
- ✅ Vacate room (frees room + notifies waiting list)
- ✅ Fee management (6-month period, partial/full payment)
- ✅ Department-wise grouping
- ✅ Block-wise room distribution
- ✅ Financial summary + occupancy stats
- ✅ Admin role management (Super Admin / Warden / Staff)
- ✅ Toggle admin active/inactive
- ✅ Cannot delete/deactivate own account
