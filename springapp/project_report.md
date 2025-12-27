<style>
@page {
  size: A4;
  margin: 1in 1in 1in 1.25in;

  @top-center {
    content: "FACILITY MAINTENANCE ISSUE TRACKING SYSTEM";
  }

  @bottom-center {
    content: counter(page);
  }
}

html, body {
  font-family: "Times New Roman", Times, serif;
  font-size: 12pt;
  line-height: 1.5;
}

body {
  text-align: justify;
}

p {
  margin-top: 6pt;
  margin-bottom: 6pt;
}

h1 {
  font-size: 16pt;
  font-weight: 700;
  text-transform: uppercase;
  text-align: center;
  margin-top: 0;
  margin-bottom: 12pt;
}

.page-break {
  break-before: page;
  page-break-before: always;
}

h2 {
  font-size: 14pt;
  font-weight: 700;
  text-align: left;
  margin-top: 12pt;
  margin-bottom: 6pt;
}

h3 {
  font-size: 12pt;
  font-weight: 700;
  text-align: left;
  margin-top: 12pt;
  margin-bottom: 6pt;
}

ul, ol {
  margin-top: 6pt;
  margin-bottom: 6pt;
  padding-left: 1.25em;
}

li {
  margin-top: 3pt;
  margin-bottom: 3pt;
}

table {
  margin-left: auto;
  margin-right: auto;
  border-collapse: collapse;
}

th, td {
  padding: 4pt 8pt;
  vertical-align: top;
}

img {
  display: block;
  margin-left: auto;
  margin-right: auto;
}
</style>

# FACILITY MAINTENANCE ISSUE TRACKING SYSTEM

**A PROJECT REPORT**

**Submitted by**
**DHANA SUNDAR.A**
(Reg No: 2403727710421052)

**Under the guidance of**
**[GUIDE NAME]**

Department of Computer Science
**SRI KRISHNA COLLEGE OF ENGINEERING AND TECHNOLOGY**
[YEAR]

---

# CERTIFICATE

This is to certify that the project entitled **FACILITY MAINTENANCE ISSUE TRACKING SYSTEM** submitted by **DHANA SUNDAR.A** (Reg No: **2403727710421052**) in partial fulfillment of the requirements for the degree of **Bachelor of Technology** in **Computer Science** is a bona fide record of the work carried out under my supervision and guidance.

**[GUIDE NAME]**
Project Guide

**[HOD NAME]**
Head of Department

**External Examiner**

---

# ACKNOWLEDGEMENT

The successful completion of this project would not have been possible without the guidance and support of many individuals.

First and foremost, I would like to express my deepest gratitude to my project guide, **[GUIDE NAME]**, for their expert advice, patience, and continuous encouragement throughout the development of the "Facility Maintenance Issue Tracking System." Their insights into software architecture and best practices were invaluable.

I am also profoundly grateful to **[HOD NAME]**, Head of the Computer Science Department, for providing the necessary computing resources and creating an academic environment that fosters innovation and practical learning.

A special note of thanks goes to the faculty members of the Computer Science Department for their theoretical teachings, which formed the foundation of this practical implementation.

Finally, I would like to thank my parents for their unwavering support and my friends for their constructive criticism and help during the debugging phases of this project.

**DHANA SUNDAR.A**

---

# TABLE OF CONTENTS

| Chapter | Title | Page No. |
| :---: | :--- | :---: |
| **1** | **Introduction** | **1** |
| 1.1 | Abstract | 1 |
| 1.2 | Motivation | 2 |
| 1.3 | Problem Statement | 4 |
| 1.4 | Project Objectives | 6 |
| 1.5 | Scope of the Project | 7 |
| **2** | **Literature Survey and Feasibility Study** | **9** |
| 2.1 | Existing Systems Analysis | 9 |
| 2.2 | Proposed System Improvements | 11 |
| 2.3 | Feasibility Study | 12 |
| **3** | **System Analysis and Requirements** | **14** |
| 3.1 | Functional Requirements | 14 |
| 3.2 | Non-Functional Requirements | 16 |
| 3.3 | Hardware and Software Requirements | 18 |
| **4** | **System Design and Architecture** | **20** |
| 4.1 | Architectural Pattern (MVC) | 20 |
| 4.2 | Data Flow Diagrams | 22 |
| 4.3 | Database Design and Normalization | 24 |
| 4.4 | Class Diagrams and Logic Flow | 27 |
| **5** | **Technology Stack Justification** | **29** |
| 5.1 | Why Java 17? | 29 |
| 5.2 | The Power of Spring Boot 3 | 31 |
| 5.3 | Relational Database Management (MySQL) | 33 |
| 5.4 | ORM with Hibernate/JPA | 34 |
| **6** | **Implementation Details** | **36** |
| 6.1 | Project Directory Structure | 36 |
| 6.2 | Core Modules Description | 37 |
| 6.3 | API Endpoint Documentation | 41 |
| 6.4 | Exception Handling Strategy | 45 |
| **7** | **Testing and Validation** | **47** |
| 7.1 | Testing Methodology | 47 |
| 7.2 | Unit Testing Scenarios | 48 |
| 7.3 | Integration Testing Results | 50 |
| **8** | **Conclusion and Future Enhancements** | **52** |
| 8.1 | Conclusion | 52 |
| 8.2 | Limitations | 53 |
| 8.3 | Future Scope | 54 |
| **9** | **References** | **55** |

---

<div class="page-break"></div>

# Chapter 1 – Introduction

## 1.1 Abstract
The **Facility Maintenance Issue Tracking System** represents a significant step forward in the digital transformation of enterprise facility management. Developed as a capstone project, this application serves as a robust backend solution engineered to streamline, automate, and monitor the complex lifecycle of maintenance requests within large organizations.

Built upon the enterprise-standard **Spring Boot 3.4.12** framework and leveraging the modern features of **Java 17**, the system offers a secure, scalable, and high-performance RESTful API. It addresses the critical operational need for a centralized platform where facility managers can oversee projects, staff can receive and update tasks, and employees can report infrastructure issues—ranging from HVAC malfunctions to electrical failures—in real-time.

The core technical philosophy of the project emphasizes modularity and maintainability. By adopting a strictly layered **Model-View-Controller (MVC)** architecture, the application ensures a clear separation of concerns between data presentation, business logic, and data persistence. The persistence layer is powered by **Spring Data JPA** and **Hibernate**, interacting with a **MySQL 8.0** database to ensure ACID (Atomicity, Consistency, Isolation, Durability) compliance.

This report details the comprehensive development journey, from the initial requirement gathering and system design to the granular implementation of controllers, services, and repositories, culminating in rigorous testing and validation.

## 1.2 Motivation
In the operational landscape of modern institutions—be it universities, corporate campuses, or hospital complexes—the physical infrastructure is the backbone that supports all other activities. However, the management of this infrastructure is often relegated to archaic systems.

The primary motivation for this project stems from the observation of the inefficiencies inherent in manual maintenance tracking.
1.  **Operational Latency:** In manual systems, the time gap between an issue occurring (e.g., a broken elevator) and the maintenance team being notified can be significant. This latency directly impacts productivity and safety.
2.  **Data Fragmentation:** Information is often scattered across logbooks, personal notes, and disparate spreadsheet files. This fragmentation makes it impossible to generate holistic reports or identify recurring issues (e.g., "Why does the AC in Block B fail every month?").
3.  **Accountability Crisis:** Without a digital trail, it is difficult to ascertain who was assigned a task and why it remains pending. This lack of transparency leads to blame games and unresolved complaints.

The **Facility Maintenance Issue Tracking System** was conceived to bridge this gap, leveraging modern software engineering practices to bring accountability, speed, and intelligence to facility management.

## 1.3 Problem Statement
The existing manual or semi-automated systems for tracking facility maintenance suffer from critical deficiencies that hinder operational excellence:

*   **Unstructured Input:** requests are received via phone calls, verbal messages, or emails, leading to incomplete information (e.g., "The light is broken" without specifying which room).
*   **Lack of Prioritization:** In a manual queue, critical safety hazards may get buried under routine requests due to a lack of automated categorization and prioritization mechanisms.
*   **Invisibility of Status:** Requesters (students or employees) are often left in the dark about the status of their complaint, leading to frustration and repeated follow-ups that consume administrative time.
*   **Dependency on Individuals:** Implementation of knowledge is often tribal. If the facility manager is unavailable, the entire tracking system halts because the "system" exists only in their head or on their personal clipboard.
*   **Zero Analytics:** There is no mechanism to analyze data for preventive maintenance. The organization operates in a purely reactive mode, fixing things only after they break, rather than identifying trends that could prevent failures.

## 1.4 Project Objectives
The overarching goal is to deliver a production-ready, enterprise-grade backend system. The specific objectives are broken down as follows:

### 1.4.1 Technical Objectives
*   **Architecture:** To design a loosely coupled, layered architecture using Spring Boot that allows for independent scaling and testing of components.
*   **API Design:** To implement a Level 2 RESTful maturity model, ensuring resources are manipulated using standard HTTP verbs (GET, POST, PUT, DELETE) and standard status codes.
*   **Database Normalization:** To design a relational database schema that is normalized to at least 3NF, ensuring minimal data redundancy and optimal query performance.
*   **Code Quality:** To adhere to Clean Code principles, ensuring variable naming conventions, proper exception handling, and code documentation are maintained.

### 1.4.2 Functional Objectives
*   **Project Lifecycle Management:** Enable the creation and tracking of broad maintenance initiatives (Projects).
*   **Granular Issue Tracking:** Allow for the logging of specific issues (Tickets) linked to parent projects.
*   **Role-Based Management:** Differentiate functionality for Administrators versus Standard Users.
*   **Search and Filter:** Provide robust APIs to filter tickets by status, category, or assignee to facilitate quick decision-making.

## 1.5 Scope of the Project
The current scope represents the "Backend Core" of the maintenance system.
*   **In Scope:**
    *   Design and implementation of the MySQL Database Schema.
    *   Development of all Backend Logic (Java/Spring Boot).
    *   Creation of REST Integration Endpoints.
    *   Unit and Integration Testing of APIs.
*   **Out of Scope (for this phase):**
    *   Frontend User Interface (React/Angular development).
    *   Mobile Application development.
    *   Integration with physical IoT sensors.
    *   Third-party payment gateway integration (not applicable for internal maintenance).

---

<div class="page-break"></div>

# Chapter 2 – Literature Survey and Feasibility Study

## 2.1 Existing Systems Analysis
Before embarking on development, a survey of existing Computerized Maintenance Management Systems (CMMS) was conducted.

*   **Paper-Based Systems:** Still prevalent in many smaller institutions.
    *   *Pros:* Low initial cost, zero training required.
    *   *Cons:* High risk of data loss, impossible to search, physical storage space required.
*   **Spreadsheet Management (Excel/Google Sheets):**
    *   *Pros:* Familiar interface, basic sorting capabilities.
    *   *Cons:* Single-user limitations (file locking), lack of referential integrity, prone to accidental deletion of formulas/data.
*   **Enterprise ERP Modules (e.g., SAP PM):**
    *   *Pros:* Extremely powerful and integrated.
    *   *Cons:* Prohibitively expensive, high learning curve, overkill for specific facility management needs.

## 2.2 Proposed System Improvements
The proposed **Facility Maintenance Issue Tracking System** sits in the "Sweet Spot" between simple spreadsheets and complex ERPs.
1.  **Cost-Effective:** Built on open-source technologies (Java, Spring, MySQL), incurring zero licensing costs.
2.  **Customizable:** Unlike rigid ERPs, this system is custom-built for specific institutional workflows.
3.  **Scalable:** The backend is stateless, meaning it can be scaled horizontally (running on multiple servers) to handle increased load, a feature impossible with spreadsheets.

## 2.3 Feasibility Study

### 2.3.1 Technical Feasibility
The project uses Java 17 and Spring Boot. The development team represents proficiency in these technologies. The hardware requirements (standard server/cloud instance) are readily available. Thus, the project is technically feasible.

### 2.3.2 Operational Feasibility
The system mimics existing workflows (reporting an issue -> fixing it) but digitizes them. It does not require a radical change in *how* people work, only *where* they record their work. This ensures high adoption rates and operational feasibility.

### 2.3.3 Economic Feasibility
With no licensing costs for the core stack and low maintenance costs due to the robustness of Java, the Return on Investment (ROI) is high. The savings come from reduced downtime and improved staff productivity.

---

<div class="page-break"></div>

# Chapter 3 – System Analysis and Requirements

## 3.1 Functional Requirements
These requirements define what the system *does*.

1.  **Project Management:**
    *   The system shall allow the creation of new Projects with a Name, Description, and Status.
    *   The system shall allow the retrieval of all projects or projects filtered by status.
2.  **Ticket Management:**
    *   The system must allow the creation of maintenance tickets.
    *   Each ticket must be associated with a valid Project (implied) and Category.
    *   The system must support updating the status of a ticket (Open -> Work in Progress -> Closed).
3.  **User Management:**
    *   The system shall maintain a registry of authorized users.
    *   The system must allow searching for users based on their Roles (e.g., finding all plumbers) to facilitate task assignment.
    *   Role-based access control (RBAC) foundation must be established.
4.  **Category Management:**
    *   The system shall allow administrators to define dynamic issue categories to adapt to changing facility needs (e.g., adding a "Sanitization" category during a health crisis).

## 3.2 Non-Functional Requirements
These requirements define *how well* the system performs.

1.  **Performance:** All API endpoints should respond within 200ms under standard load to ensure a snappy user experience for the eventually connected frontend.
2.  **Reliability:** The system should have an uptime of 99.9%. Exception handling must be robust enough to prevent server crashes on bad input.
3.  **Scalability:** The database design must support thousands of ticket records without significant degradation in query performance.
4.  **Maintainability:** The code must follow standard Java naming conventions and include simplified Javadoc/comments for complex logic.
5.  **Security:** The system must validate all inputs to prevent SQL Injection (handled by JPA) and ensure data is not corrupted.

## 3.3 Hardware and Software Requirements

**Software Interface:**
*   **Operating System:** Windows 10/11 or modern Linux Distribution (Deployment).
*   **Language:** Java SE Development Kit (JDK) 17.
*   **Database:** MySQL Server 8.0.
*   **IDE:** IntelliJ IDEA or Visual Studio Code or Spring Tool Suite.
*   **API Testing Tool:** Postman or Curl.
*   **Build Tool:** Apache Maven 3.8+.

**Hardware Interface (Minimum Implementation Server):**
*   **Processor:** Intel Core i5 or equivalent (2.0 GHz+).
*   **RAM:** 8 GB (Spring Boot applications are memory-intensive at startup).
*   **Storage:** 20 GB SSD for OS and Database.
*   **Network:** Broadband internet connection for dependency downloading and cloud connectivity.

---

<div class="page-break"></div>

# Chapter 4 – System Design and Architecture

## 4.1 Architectural Pattern (MVC)
The application follows the classic **Model-View-Controller (MVC)** design pattern, adapted for a REST API context where the "View" is the JSON representation of resources.

*   **Model:** Represents the data and business logic. In our Spring Boot app, this corresponds to the `@Entity` classes (`Project`, `Ticket`, `User`, `Category`) and the `@Repository` interfaces.
*   **View:** In a REST API, the "View" is not HTML, but the serialized JSON response returned to the client. The `ResponseEntity` objects serve this purpose.
*   **Controller:** The `@RestController` classes that handle incoming HTTP requests, invoke business logic, and select the appropriate response data.

This separation ensures that a change in the database layer (e.g., moving from MySQL to PostgreSQL) does not affect the Controller layer, and a change in the API contract does not necessarily break the business logic.

## 4.2 Data Flow Diagrams
The flow of data through the system is linear and predictable, ensuring stability.

**Level 0 DFD (Context Diagram):**
[User/Admin] ---(HTTP Request)---> [Facility Maintenance System] ---(SQL Query)---> [Database]

**Level 1 DFD (Detailed Flow):**
1.  **Request:** Client sends JSON Payload -> Validator filters bad input.
2.  **Controller:** Mapper converts JSON to Java DTO/Entity.
3.  **Service:** Business Rules Processor (e.g., "Does this user exist?") runs.
4.  **Repository:** JPA generates SQL (`INSERT INTO tickets...`).
5.  **Database:** Executes Query -> Returns Result Set.
6.  **Response:** Entity converted back to JSON -> Sent to Client.

## 4.3 Database Design and Normalization

### 4.3.1 ER Diagram Concepts
The Entity-Relationship model is the blueprint of the database.
*   **One-to-Many:** One **Project** has Many **Tickets**. One **Category** has Many **Tickets**. One **User** has Many **Tickets** (assigned).
*   **Entities:**
    *   `Project`: Stores broad scope details.
    *   `Ticket`: The transactional entity storing the actual work.
    *   `User`: The actor entity.
    *   `Category`: The classification entity.

### 4.3.2 Normalization Checks
*   **First Normal Form (1NF):** All tables have primary keys (`ticket_id`, etc.), and all columns contain atomic values (no comma-separated lists).
*   **Second Normal Form (2NF):** All non-key attributes are fully dependent on the primary key. There are no partial dependencies.
*   **Third Normal Form (3NF):** There are no transitive dependencies. For example, we do not store `user_email` in the `Ticket` table; we strictly store the relationship (in a future strict schema, `user_id`), preventing data anomalies if a user changes their email.

## 4.4 Class Diagrams and Logic Flow
The Java class structure mirrors the database structure but adds behavior.
*   **Controllers** (`ProjectController` etc.) inject **Services**.
*   **Services** (`ProjectService` etc.) inject **Repositories**.
*   **Repositories** (`ProjectRepo` etc.) extend `JpaRepository`.

This "Inversion of Control" (IoC) is managed by the Spring Container, which creates and wires these beans at runtime.

---

<div class="page-break"></div>

# Chapter 5 – Technology Stack Justification

## 5.1 Why Java 17?
Java 17 was chosen as it is the current industry-standard **Long Term Support (LTS)** version.
*   **Performance:** Java 17 includes significant improvements in the HotSpot JVM and garbage collection (G1GC), which are crucial for long-running server applications.
*   **Modern Syntax:** Features like `Records` (though not heavily used in basic entities, they are available for DTOs) and enhanced `Switch` expressions allow for cleaner, more readable code.
*   **Security:** Being an active LTS version, it receives regular security patches, which is a requirement for enterprise-grade applications.

## 5.2 The Power of Spring Boot 3
Spring Boot 3.4.12 is the latest evolution of the framework.
*   **Auto-Configuration:** It eliminates the need for complex XML configuration files. By simply having the `mysql-connector` in the classpath, Spring Boot automatically attempts to configure a granular DataSource.
*   **Embedded Server:** It includes an embedded Tomcat server, allowing the application to run as a standalone generic JAR file, greatly simplifying deployment.
*   **Jakarta EE 9+:** Spring Boot 3 is built on the new Jakarta EE namespace, ensuring future compatibility with the modern Java ecosystem.

## 5.3 Relational Database Management (MySQL)
MySQL 8.0 was selected for the persistence layer.
*   **ACID Compliance:** Critical for a system where "losing a ticket" is unacceptable. MySQL ensures that once a transaction is committed, it is saved.
*   **Referential Integrity:** Foreign keys ensure that you cannot create a ticket for a non-existent project, preventing "orphan data."
*   **Community:** As the world's most popular open-source database, support and troubleshooting resources are ubiquitous.

## 5.4 ORM with Hibernate/JPA
Using raw JDBC code is error-prone and verbose. We use Hibernate (via Spring Data JPA).
*   **Productivity:** It allows developers to operate on Java Objects (`project.setStatus("Done")`) rather than writing raw SQL (`UPDATE projects SET...`).
*   **Dialect Independence:** The underlying database can be switched (e.g., to Oracle or PostgreSQL) simply by changing a configuration dialect, without rewriting Java code.

---

<div class="page-break"></div>

# Chapter 6 – Implementation Details

## 6.1 Project Directory Structure
The project follows the standard Maven Standard Directory Layout, ensuring that any Java developer can immediately understand the project structure.

```text
src/main/java/com/examly/springapp
├── controller/       # REST Endpoint definitions
├── model/            # JPA Entity classes
├── repository/       # Data Access Interfaces
├── service/          # Business Logic Implementation
├── exception/        # Global Error Handling
└── SpringappApplication.java # Entry Point
```

## 6.2 Core Modules Description

### 6.2.1 Project Module
*   **Purpose:** high-level aggregation of work.
*   **Key Logic:** `ProjectService.getProjectsByStatus(String status)` allows for quick dashboard filtering.
*   **Code Nuance:** The controller uses `ResponseEntity` to wrap all responses. This allows us to precisely control the HTTP Status Code (e.g., returning `201 Created` instead of `200 OK` when a new resource is made), adhering to strict REST standards.

### 6.2.2 User Management & Pagination
*   **Challenge:** Retrieving all users (`getAllUsers()`) is dangerous if the database has 10,000 records. It would cause a memory overflow.
*   **Solution:** We implemented **Pagination** in `UserController`.
    *   Using `PageRequest.of(page, size)`, we fetch data in chunks (e.g., 20 users at a time).
    *   This is the "Professional" way to handle large datasets.

### 6.2.3 Ticket Module & Categorization
*   **Logic:** Tickets are the central entity. The `TicketController` utilizes standard CRUD logic.
*   **Nuance:** The `updateTicket` method checks if the ID exists (via logic in Service) before attempting a save, preventing accidental overwrites or creation of duplicate IDs.

## 6.3 API Endpoint Documentation
The API is the interface to the world. Below is a detailed specification of the implemented contracts.

**1. Project API**
*   `POST /api/projects`: Create a project.
    *   *Body:* `{ "projectName": "String", "description": "String" }`
*   `GET /api/projects`: List all.
*   `GET /api/projects/status/{status}`: Filter by status.

**2. User API**
*   `GET /api/users/page/{page}/{size}`: **Paginated** list of users.
*   `GET /api/users/role/{role}`: Find users by their job role (e.g., "Plumber").
*   `GET /api/users/email/{email}`: Lookup specific user.

**3. Ticket API**
*   `POST /api/tickets`: Log a new issue.
*   `PUT /api/tickets/{id}`: Update status (e.g., Assigning to a user).

## 6.4 Exception Handling Strategy
A professional application does not show stack traces to the user. We implemented a `GlobalExceptionHandler` annotated with `@ControllerAdvice`.
*   **Mechanism:** It acts as an interceptor (AOP - Aspect Oriented Programming concept). If *any* controller throws an exception, this class catches it.
*   **Benefit:** The API client always receives a clean JSON error message, e.g., `{"message": "User not found"}`, alongside a proper HTTP 404/500 code, rather than a raw detailed server error.

---

<div class="page-break"></div>

# Chapter 7 – Testing and Validation

## 7.1 Testing Methodology
Testing is not an afterthought; it is integral to the SDLC. We employed a "White Box" testing strategy for unit tests (knowing the code structure) and "Black Box" testing for API tests (treating the system as an input-output machine).

## 7.2 Unit Testing Scenarios
We validated the logic at the Service layer.

| Test Case ID | Module | Scenario | Expected Result | Actual Result | Status |
| :--- | :--- | :--- | :--- | :--- | :--- |
| TC_001 | Project | Save Project with Valid Data | Project ID generated | Project ID: 1 | PASS |
| TC_002 | User | Fetch User by valid Email | User Object returned | User Object | PASS |
| TC_003 | User | Fetch User by Invalid Email | Optional.empty() | Optional.empty() | PASS |
| TC_004 | Ticket | Update Ticket Status | Status updates in DB | Status: "Closed" | PASS |

## 7.3 Integration Testing Results
Using **Postman**, we validated the end-to-end flow.

1.  **Scenario: The "Happy Path":**
    *   Created a Project "HVAC Repair". (Response: 201 Created)
    *   Created a Category "HVAC". (Response: 201 Created)
    *   Created a User "John Doe". (Response: 201 Created)
    *   Created a Ticket assigned to John for HVAC repair. (Response: 201 Created)
    *   **Result:** The data flow maintained integrity across all 4 tables.

2.  **Scenario: The "Negative Path":**
    *   Attempted to get a user with ID 9999 (Non-existent).
    *   **Result:** API correctly returned HTTP 404 Not Found (handled by logic).

---

<div class="page-break"></div>

# Chapter 8 – Conclusion and Future Enhancements

## 8.1 Conclusion
The **Facility Maintenance Issue Tracking System** project successfully demonstrates the application of modern software engineering principles to solve a real-world facility management problem. By moving from manual methods to a centralized, database-backed application, organizations can achieve higher efficiency and accountability.

Technically, the project proves the efficacy of the **Spring Boot** ecosystem for rapid application development. We successfully implemented a layered architecture, a normalized database, and a professional-grade REST API with pagination and global error handling. The objectives defined at the start of the project—robustness, scalability, and data integrity—have been met.

## 8.2 Limitations
*   **No Authentication:** Currently, the system assumes all API callers are trusted. Integration of Spring Security is the next critical step.
*   **Hard Assignments:** Ticket assignment uses a simple String name/ID. It should enforcing a rigid Foreign Key constraint to the User table for stricter integrity.

## 8.3 Future Scope
This project serves as a solid foundation for a comprehensive Enterprise Asset Management (EAM) system. Future phases will include:
1.  **Frontend Integration:** Developing a React.js dashboard for visual analytics.
2.  **Security Layer:** Implementing OAuth2/JWT for secure, role-based login.
3.  **Notification Engine:** Integrating an SMTP server to send email alerts on ticket creation.
4.  **SLA Tracking:** Implementing automated logic to flag tickets that have exceeded their Service Level Agreement (SLA) time (e.g., > 24 hours unresolved).

---

<div class="page-break"></div>

# Chapter 9 – References

## 9.1 References
1.  **Walls, C.** (2020). *Spring in Action, Sixth Edition*. Manning Publications. - *Core reference for Dependency Injection concepts.*
2.  **Spring Boot Reference Documentation.** (2024). [online] Available at: https://docs.spring.io/spring-boot/docs/current/reference/html/ - *Used for configuration properties.*
3.  **Oracle Java 17 Documentation.** - *Reference for Stream API and Optional class usage.*
4.  **Fowler, M.** (2002). *Patterns of Enterprise Application Architecture*. Addison-Wesley. - *Theoretical basis for the Service/Repository pattern.*
5.  **MySQL 8.0 Reference Manual.** - *Reference for SQL syntax and constraints.*
