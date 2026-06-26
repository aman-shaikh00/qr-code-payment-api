# QR Code Payment API

A RESTful QR Code Payment API built using Spring Boot, Spring Data JPA, Hibernate, and PostgreSQL. The application enables merchants to register, generate unique QR codes, receive customer payments, and maintain payment history using UUID-based QR identification.

---

# Features

## Merchant Management

* Register Merchant
* View All Merchants

## QR Code Management

* Generate QR Code
* Generate Unique UUID for every QR
* Retrieve QR Code using UUID

## Payment Processing

* Scan QR (UUID)
* Make Payment
* Payment Validation
* Payment Status Tracking

## Payment History

* View All Payments
* Merchant Payment Records

---

# Tech Stack

## Backend

* Java 17
* Spring Boot 3
* Spring Data JPA
* Hibernate

## Database

* PostgreSQL

## Utilities

* Lombok
* Validation
* UUID

## Build Tool

* Maven

---

# Project Structure

```text
src/main/java/com/qrpayment
│
├── controller
│   ├── MerchantController.java
│   ├── QRCodeController.java
│   └── PaymentController.java
│
├── dto
│   ├── MerchantRequest.java
│   ├── QRCodeRequest.java
│   └── PaymentRequest.java
│
├── entity
│   ├── Merchant.java
│   ├── QRCode.java
│   ├── Payment.java
│   └── PaymentStatus.java
│
├── repository
│   ├── MerchantRepository.java
│   ├── QRCodeRepository.java
│   └── PaymentRepository.java
│
├── service
│   ├── MerchantService.java
│   ├── QRCodeService.java
│   └── PaymentService.java
│
└── QrCodePaymentApiApplication.java
```

---

# Database Design

## merchants

| Column        | Type    |
| ------------- | ------- |
| id            | BIGINT  |
| business_name | VARCHAR |
| email         | VARCHAR |
| upi_id        | VARCHAR |

---

## qr_codes

| Column      | Type      |
| ----------- | --------- |
| id          | BIGINT    |
| uuid        | VARCHAR   |
| created_at  | TIMESTAMP |
| active      | BOOLEAN   |
| merchant_id | BIGINT    |

---

## payments

| Column       | Type      |
| ------------ | --------- |
| id           | BIGINT    |
| amount       | NUMERIC   |
| payer_name   | VARCHAR   |
| payment_time | TIMESTAMP |
| status       | VARCHAR   |
| qr_code_id   | BIGINT    |

---

# Entity Relationship

```text
Merchant
    │
    └──────── QRCode
                   │
                   └──────── Payment
```

---

# UUID Generation

Each generated QR Code receives a globally unique identifier.

```java
UUID.randomUUID().toString();
```

Example

```text
4f9aef2d-0c9d-48f3-a0d4-f7f88d4f4d67
```

---

# Payment Status

```java
SUCCESS
FAILED
PENDING
```

---

# API Endpoints

## Merchant

### Create Merchant

```http
POST /api/merchants
```

Request

```json
{
  "businessName":"Tech Store",
  "email":"techstore@gmail.com",
  "upiId":"techstore@upi"
}
```

---

### Get All Merchants

```http
GET /api/merchants
```

---

## QR Code

### Generate QR

```http
POST /api/qrcode
```

Request

```json
{
  "merchantId":1
}
```

Response

```json
{
  "id":1,
  "uuid":"4f9aef2d-0c9d-48f3-a0d4-f7f88d4f4d67",
  "active":true
}
```

---

### Get QR by UUID

```http
GET /api/qrcode/{uuid}
```

Example

```http
GET /api/qrcode/4f9aef2d-0c9d-48f3-a0d4-f7f88d4f4d67
```

---

## Payment

### Make Payment

```http
POST /api/payments
```

Request

```json
{
  "uuid":"4f9aef2d-0c9d-48f3-a0d4-f7f88d4f4d67",
  "payerName":"Aman",
  "amount":1500
}
```

Response

```json
{
  "id":1,
  "amount":1500,
  "status":"SUCCESS"
}
```

---

### Get Payment History

```http
GET /api/payments
```

---

# Payment Workflow

```text
Merchant Registration
        │
Generate QR Code
        │
Generate UUID
        │
Customer Scans QR
        │
Enter Payment Amount
        │
Payment Processed
        │
Payment History Updated
```

---

# PostgreSQL Configuration

## Create Database

```sql
CREATE DATABASE qr_payment;
```

## application.properties

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/qr_payment
spring.datasource.username=postgres
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8080
```

---

# Running the Application

## Build

Windows

```powershell
.\mvnw.cmd clean install
```

Linux / macOS

```bash
./mvnw clean install
```

---

## Run

Windows

```powershell
.\mvnw.cmd spring-boot:run
```

Linux / macOS

```bash
./mvnw spring-boot:run
```

---

# Sample SQL Data

## Merchant

```sql
INSERT INTO merchants(business_name,email,upi_id)
VALUES
('Tech Store','techstore@gmail.com','techstore@upi');
```

---

## QR Code

```sql
INSERT INTO qr_codes(uuid,created_at,active,merchant_id)
VALUES
('4f9aef2d-0c9d-48f3-a0d4-f7f88d4f4d67',NOW(),true,1);
```

---

## Payment

```sql
INSERT INTO payments(amount,payer_name,payment_time,status,qr_code_id)
VALUES
(1500,'Aman',NOW(),'SUCCESS',1);
```

---

# Verification Queries

```sql
SELECT * FROM merchants;

SELECT * FROM qr_codes;

SELECT * FROM payments;
```

---

# Example Output

## merchants

```text
id | business_name | email | upi_id
```

---

## qr_codes

```text
id | uuid | active | merchant_id
```

---

## payments

```text
id | amount | payer_name | status | qr_code_id
```

---

# Suggested GitHub Screenshots

```text
01-create-merchant.png
02-get-merchants.png
03-generate-qr.png
04-get-qr-by-uuid.png
05-make-payment.png
06-payment-history.png
07-merchants-table.png
08-qr-codes-table.png
09-payments-table.png
10-invalid-uuid.png
11-inactive-qr.png
```

---

# Skills Demonstrated

* Spring Boot REST APIs
* PostgreSQL
* Spring Data JPA
* Hibernate ORM
* UUID Generation
* QR Code Workflow
* Payment Processing
* Merchant Management
* DTO Pattern
* Repository Pattern
* Service Layer Architecture
* Entity Relationships
* Business Rule Validation
* Maven

---

# What I Learned

* UUID Generation
* QR Code-Based Payment Flow
* Merchant Payment Systems
* REST API Design
* Entity Relationships
* PostgreSQL Integration
* Spring Boot Project Structure
* Financial Transaction Tracking

---

# Author

**Aman**

Java Backend Developer

Spring Boot | PostgreSQL | Hibernate | UUID | REST APIs | Payment Systems
