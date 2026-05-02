# 📦 Shipment Management API — Spring Boot + JPA

A Spring Boot REST API application to manage shipments using **JPA** and **MySQL**.  
Supports **Add Shipment (POST)** and **Update Shipment (PUT)** operations.

---

## 🛠️ Tech Stack

| Technology       | Version     |
|-----------------|-------------|
| Java            | 17+         |
| Spring Boot     | 4.0.6       |
| Spring Data JPA | (included)  |
| MySQL           | 8.x         |
| Maven Wrapper   | (included)  |

---

## 📁 Package Structure

```
com.klef.fsad.exam.fsadendsem
├── controller
│   └── ShipmentController.java
├── model
│   └── Shipment.java
├── repository
│   └── ShipmentRepository.java
├── service
│   └── ShipmentService.java

```

---

## ⚙️ Configuration — `application.properties`

```properties
spring.application.name=fsadendsem

# MySQL DataSource
spring.datasource.url=jdbc:mysql://localhost:3306/fsadendexam?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=root

# JPA / Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect

# Server
server.port=8080
```

> **Note:** Change `spring.datasource.password` to match your local MySQL password before running.  
> The database `fsadendexam` is **auto-created** on first startup.

---

## 🚀 How to Run

```bash
# Clone the repository
git clone <your-repo-url>
cd fsadendsem

# Run with Maven Wrapper (no Maven install needed)
.\mvnw.cmd spring-boot:run
```

The server starts at **`http://localhost:8080`**.  
Hibernate automatically creates the `shipment` table in `fsadendexam`.

---

## 🗃️ Shipment Entity Fields

| Field         | Type    | Required | Description                              |
|--------------|---------|----------|------------------------------------------|
| `shipmentId` | int     | ✅ Yes   | **Manual ID — must be provided by user** |
| `name`       | String  | ✅ Yes   | Name/label of the shipment               |
| `date`       | String  | No       | Shipment date (e.g. `"2026-05-02"`)      |
| `status`     | String  | No       | Current status (e.g. `"Pending"`)        |
| `source`     | String  | No       | Origin location                          |
| `destination`| String  | No       | Destination location                     |
| `weight`     | double  | No       | Weight in kg                             |

> ⚠️ `shipmentId` is **NOT auto-generated**. It must always be supplied manually in the request body.

---

## 📬 API Endpoints

### 1. ➕ Add Shipment — `POST /shipment/add`

**URL:**
```
POST http://localhost:8080/shipment/add
```

**Headers:**
```
Content-Type: application/json
```

**Request Body:**
```json
{
  "shipmentId": 101,
  "name": "Express Cargo",
  "date": "2026-05-02",
  "status": "Pending",
  "source": "Chennai",
  "destination": "Hyderabad",
  "weight": 12.5
}
```

**Success Response — `201 Created`:**
```
Shipment added successfully with ID: 101
```

**Error — Missing or zero ID — `400 Bad Request`:**
```
Shipment ID must be provided manually and cannot be zero or null.
```

**Error — Duplicate ID — `400 Bad Request`:**
```
Shipment with ID 101 already exists.
```

---

### 2. ✏️ Update Shipment — `PUT /shipment/update/{id}`

**URL:**
```
PUT http://localhost:8080/shipment/update/101
```

**Headers:**
```
Content-Type: application/json
```

**Request Body:**
```json
{
  "name": "Express Cargo Updated",
  "date": "2026-05-03",
  "status": "In Transit",
  "source": "Chennai",
  "destination": "Mumbai",
  "weight": 15.0
}
```

**Success Response — `200 OK`:**
```
Shipment updated successfully for ID: 101
```

**Error — ID Not Found — `404 Not Found`:**
```
Shipment not found with ID: 101
```

---

## 🧪 Testing with Postman

1. Open **Postman**.
2. Set the **method** (`POST` or `PUT`) and **URL** as shown above.
3. Go to the **Body** tab → select **raw** → choose **JSON**.
4. Paste the request body JSON.
5. Click **Send**.

### Postman Screenshots Guide

| Step | Action |
|------|--------|
| 1    | Set method to `POST`, URL to `http://localhost:8080/shipment/add` |
| 2    | Body → raw → JSON → paste the Add Shipment JSON |
| 3    | Send → expect `201 Created` |
| 4    | Change method to `PUT`, URL to `http://localhost:8080/shipment/update/101` |
| 5    | Paste the Update Shipment JSON → Send → expect `200 OK` |

---

## 🗄️ Verify Data in MySQL

After running the API, connect to MySQL and run:

```sql
USE fsadendexam;
SELECT * FROM shipment;
```

You should see your inserted/updated records.

---

## 📝 License

This project is created for academic purposes — **KLEF FSAD End Semester Exam**.
