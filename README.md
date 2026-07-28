# 🚀 Rest Assured Swagger Petstore API Automation Framework

A scalable **REST API Automation Testing Framework** built using **Java, Rest Assured, TestNG, and Maven** for automating the Swagger Petstore APIs.

The framework follows industry-standard automation practices such as **Page-like endpoint design, reusable utilities, POJO-based payloads, logging, reporting, and data-driven testing**.

---

# 📌 Tech Stack

- Java
- Rest Assured
- TestNG
- Maven
- Log4j2
- Extent Reports
- Java Faker
- Jackson
- Swagger (OpenAPI)
- Git & GitHub

---

# 📂 Project Structure

```
ApiTesting
│
├── src
│   ├── main
│   │   ├── java
│   │   │   ├── api.endpoints
│   │   │   ├── api.payload
│   │   │   └── api.utilities
│   │   │
│   │   └── resources
│   │
│   └── test
│       ├── java
│       │   └── api.test
│       │
│       └── resources
│           └── images
│
├── testData
├── logs
├── test-output
├── pom.xml
├── testng.xml
└── README.md
```

---

# ✨ Features

- REST API Automation
- CRUD API Testing
- POJO-based Request Payloads
- Request Specification using Rest Assured
- Response Validation
- Status Code Validation
- Header Validation
- JSON Response Validation
- Java Faker for Dynamic Test Data
- Log4j2 Logging
- Extent Reports
- TestNG Framework
- Test Dependency using `dependsOnMethods`
- Maven Build Management
- Command Line Test Execution
- Reusable Endpoint Classes

---

# 🧪 Modules Covered

## ✅ User Module

- Create User
- Get User
- Update User
- Delete User

---

## ✅ Pet Module

- Add Pet
- Get Pet by ID
- Update Pet
- Delete Pet
- Verify Deleted Pet
- Find Pets by Status
- Upload Pet Image

---

## 🚧 Store Module

Coming Soon

---

# ⚙️ Prerequisites

- Java 17+
- Maven
- Eclipse IDE
- Git

---

# ▶️ Running the Project

### Clone Repository

```bash
git clone https://github.com/<YOUR_USERNAME>/RestAssured-Swagger-Project.git
```

### Navigate to Project

```bash
cd RestAssured-Swagger-Project
```

### Clean Project

```bash
mvn clean
```

### Compile Project

```bash
mvn compile
```

### Execute Tests

```bash
mvn test
```

### Execute Complete Build

```bash
mvn clean test
```

You can also execute the suite using:

- `testng.xml`
- Eclipse TestNG Runner

---

# 📊 Reporting

- TestNG Reports
- Extent Reports
- Log4j2 Logs
- Maven Surefire Reports

---

# 📁 Test Data

- Java Faker
- JSON Payloads
- Image Upload Resources

---

# 🎯 Framework Highlights

- Layered Project Structure
- Reusable Endpoint Methods
- POJO Serialization
- Dynamic Test Data
- API Chaining
- Maven Integration
- TestNG Integration
- Logging & Reporting
- Easily Extendable for New APIs

---

# 🛠 Planned Enhancements

- JSON Schema Validation
- Data Providers
- Negative Test Scenarios
- Store Module Automation
- CI/CD with Jenkins
- GitHub Actions
- Docker Integration

---

# 👨‍💻 Author

**Arijit Mukherjee**

GitHub:
https://github.com/arijitmukherjee1603-jpg

---

## ⭐ If you found this project useful, consider giving it a Star!