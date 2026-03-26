# Scholarship Management System - Complete Project Documentation

## 📋 Table of Contents
1. [Project Overview](#project-overview)
2. [Technology Stack](#technology-stack)
3. [Backend Features](#backend-features)
4. [Frontend Features](#frontend-features)
5. [System Architecture](#system-architecture)
6. [Database Schema](#database-schema)
7. [API Endpoints](#api-endpoints)
8. [Security Implementation](#security-implementation)
9. [User Roles & Permissions](#user-roles--permissions)

---

## 🎯 Project Overview

**Scholarship Management System** is a full-stack web application designed to streamline the scholarship application and management process. It provides a comprehensive platform for students to discover, apply for scholarships, and track their applications, while enabling administrators to manage scholarships and review applications efficiently.

---

## 🛠️ Technology Stack

### Backend
- **Framework**: Spring Boot 3.4.2
- **Language**: Java 21 (JavaSE-21 LTS)
- **Database**: MySQL 8
- **ORM**: Spring Data JPA / Hibernate
- **Security**: Spring Security with JWT Authentication
- **Password Encryption**: BCrypt
- **Validation**: Jakarta Validation API
- **Documentation**: SpringDoc OpenAPI (Swagger UI)
- **Build Tool**: Maven
- **Additional Libraries**:
  - Lombok (Code generation)
  - JWT (io.jsonwebtoken:jjwt-api v0.11.5)

### Frontend
- **Framework**: React 19.2.4
- **Language**: JavaScript (ES6+)
- **UI Framework**: React Bootstrap 2.10.10 / Bootstrap 5.3.8
- **Routing**: React Router DOM 7.13.1
- **HTTP Client**: Axios 1.13.6
- **State Management**: React Context API
- **Notifications**: React Toastify 11.0.5
- **Icons**: React Icons 5.5.0
- **JWT Handling**: jwt-decode 4.0.0
- **Testing**: Jest, React Testing Library

---

## 🚀 Backend Features

### 1. **Authentication & Authorization System**
- **JWT-based Authentication**: Stateless authentication using JSON Web Tokens
- **User Registration**: 
  - Support for two roles: Student and Admin
  - Email and username uniqueness validation
  - Password encryption using BCrypt
  - Automatic user activation upon registration
- **User Login**: 
  - Credentials validation
  - Token generation with 24-hour expiration
  - Role-based claims in JWT token
- **Security Filter**: Custom JWT filter to validate tokens on each request

### 2. **Scholarship Management**
- **Create Scholarship** (Admin only):
  - Title, description, category
  - Minimum CGPA requirement
  - Maximum income eligibility
  - Scholarship amount
  - Application deadline
  - Provider information
  - Award count tracking
- **View All Scholarships**: 
  - Paginated list (10 items per page)
  - Public access for viewing
- **Delete Scholarship** (Admin only)
- **Eligible Scholarships**: 
  - Automatic filtering based on student profile
  - Matches CGPA, income, and category criteria

### 3. **Student Profile Management**
- **Profile Creation/Update**:
  - Full name
  - Academic records (10th marks, 12th marks, CGPA)
  - Annual family income
  - Category (General, OBC, SC/ST, etc.)
  - Special categories:
    - Person with Disability
    - Sports Quota
    - Ex-Servicemen Child
- **Profile Validation**: Ensures all required fields are completed
- **One-to-One Relationship**: Each user can have only one student profile

### 4. **Application Management**
- **Apply for Scholarship** (Student only):
  - Prevents duplicate applications
  - Automatic application date recording
  - Initial status: PENDING
- **View My Applications** (Student):
  - List all applications submitted by the logged-in student
  - Display application status and dates
- **View All Applications** (Admin):
  - Paginated view of all applications
  - Student details, scholarship info, and status
- **Update Application Status** (Admin):
  - Approve or Reject applications
  - Status tracking: PENDING, APPROVED, REJECTED

### 5. **Notification System**
- **Automatic Notifications**: 
  - Sent to users for important events
  - Application status changes
  - New scholarship announcements
- **View Notifications**: 
  - User-specific notification feed
  - Read/Unread status tracking
  - Timestamp for each notification
- **Mark as Read**: Users can mark notifications as read

### 6. **Data Transfer Objects (DTOs)**
- **ApiResponse**: Standardized API response format with success/error messages
- **LoginRequestDTO**: Login credentials
- **RegisterRequestDTO**: Registration data with role selection
- **ScholarshipDTO**: Scholarship information for API responses
- **StudentDTO**: Student profile data
- **ApplicationDTO**: Application details with nested student and scholarship info
- **NotificationDTO**: Notification data

### 7. **Security Configuration**
- **CORS Support**: Configured for React frontend (localhost:3000)
- **Stateless Sessions**: No server-side session management
- **Role-Based Access Control**: 
  - Public endpoints: Auth, view scholarships
  - Student-only endpoints: Profile, apply, view eligible scholarships
  - Admin-only endpoints: Create/delete scholarships, manage applications
- **Swagger Documentation**: API documentation available at `/swagger-ui.html`

### 8. **Database Features**
- **Automatic Timestamps**: Created_at fields for auditing
- **Cascade Operations**: Proper relationship management
- **Unique Constraints**: 
  - User credentials (username, email)
  - One application per student per scholarship
- **Soft Validation**: Jakarta validation annotations on entities

---

## 💻 Frontend Features

### 1. **Authentication Flow**
- **Login Page**:
  - Modern split-screen design
  - Brand identity display
  - Username/password authentication
  - Auto-redirect to dashboard on success
  - Role detection and storage
  - Loading states for better UX
- **Registration Page**:
  - User-friendly form with floating labels
  - Role selection (Student/Admin)
  - Email validation
  - Success/error toast notifications
  - Auto-redirect to login after registration

### 2. **Dashboard**
- **Role-Based Dashboard**:
  - Different views for Students and Admins
- **Statistics Cards**:
  - Total Scholarships (Admin only)
  - Total Applications
  - Approved Applications
  - Pending Applications
  - Rejected Applications
- **Profile Completion Warning**: 
  - Alert for students with incomplete profiles
  - Reminder to complete profile before applying
- **Color-Coded Stats**: Visual indicators with icons

### 3. **Student Features**

#### Profile Management
- **Comprehensive Profile Form**:
  - Personal details (name, category)
  - Academic records (10th, 12th, CGPA)
  - Financial information (annual income)
  - Special category toggles (disability, sports, ex-servicemen)
- **Form Validation**: Client-side validation for all fields
- **Auto-Save**: Profile updates saved to backend
- **Loading States**: Skeleton loaders while fetching data

#### Scholarship Browsing
- **All Scholarships View**:
  - Tabular display of all available scholarships
  - Key details: Title, category, CGPA requirement, income limit, amount, deadline
  - Direct apply button for each scholarship
  - Pagination for large datasets
- **Eligible Scholarships**:
  - Filtered list based on student profile
  - Only shows scholarships matching eligibility criteria
  - Requires completed profile
  - Quick apply functionality

#### Application Tracking
- **My Applications Page**:
  - Complete list of submitted applications
  - Application ID, scholarship title, applied date
  - Status badges (color-coded):
    - Yellow: Pending
    - Green: Approved
    - Red: Rejected
  - Empty state with helpful message

### 4. **Admin Features**

#### Scholarship Management
- **Create Scholarship Modal**:
  - Form with all scholarship details
  - Date picker for deadline
  - Validation before submission
- **Scholarships Table**:
  - View all created scholarships
  - Delete functionality with confirmation
  - Pagination support

#### Application Management
- **Applications Dashboard**:
  - Complete view of all student applications
  - Student information (name, CGPA)
  - Scholarship details
  - Application date and status
- **Review Actions**:
  - Approve/Reject buttons for pending applications
  - Confirmation dialog before status change
  - Visual feedback for reviewed applications
  - Disables actions after review

### 5. **Notification System**
- **Notification Feed**:
  - Chronological list of all notifications
  - Visual distinction between read/unread
  - Blue accent border for unread notifications
  - Timestamp display
- **Mark as Read**: Button to mark individual notifications
- **Empty State**: Message when no notifications exist

### 6. **Navigation & Layout**

#### Sidebar Navigation
- **Brand Identity**: "ScholarTech" logo with accent dot
- **Role-Based Menu Items**:
  - **Student Menu**:
    - Dashboard
    - My Profile
    - Scholarships
    - Eligible Scholarships
    - My Applications
    - Notifications
  - **Admin Menu**:
    - Dashboard
    - Manage Scholarships
    - Manage Applications
    - Notifications
- **Active State Highlighting**: Visual indicator for current page
- **Logout Button**: At the bottom of sidebar

#### Top Navbar
- **User Information**: Welcome message with username
- **App Branding**: Consistent across pages
- **Responsive Design**: Adapts to different screen sizes

### 7. **UI/UX Features**
- **Modern Design**: 
  - Gradient buttons and accents
  - Card-based layouts
  - Shadow effects for depth
  - Professional color scheme
- **Responsive Layout**: 
  - Mobile-friendly design
  - Bootstrap grid system
  - Flexible components
- **Loading States**: 
  - Spinner component for async operations
  - Skeleton screens
  - Disabled buttons during processing
- **Toast Notifications**: 
  - Success/error feedback
  - Auto-dismiss after 3 seconds
  - Color-coded by message type
- **Icons**: 
  - React Icons library
  - Consistent icon usage throughout
  - Visual hierarchy

### 8. **Route Protection**
- **ProtectedRoute**: Requires authentication
- **StudentRoute**: Requires ROLE_STUDENT
- **AdminRoute**: Requires ROLE_ADMIN
- **Auto-Redirect**: 
  - Unauthenticated users → Login
  - Unauthorized access → 404/Dashboard
- **Default Route**: `/` redirects to `/dashboard`

### 9. **State Management**
- **AuthContext**: 
  - Global authentication state
  - User information
  - Role management
  - Login/logout functions
  - Token validation on app load
- **Local Storage**: 
  - JWT token persistence
  - Role persistence
  - Auto-logout on token expiration

### 10. **API Integration**
- **Axios Instance**: 
  - Centralized API configuration
  - Base URL: `http://localhost:8080`
  - Automatic token injection in headers
  - Response interceptors for global error handling
  - Auto-logout on 401 responses
- **Service Layer**:
  - `authService.js`: Login, register
  - `scholarshipService.js`: CRUD operations, eligible scholarships
  - `applicationService.js`: Apply, view, update status
  - `studentService.js`: Profile CRUD
  - `notificationService.js`: Fetch, mark as read

---

## 🏗️ System Architecture

### Architecture Pattern
- **Backend**: Layered Architecture (Controller → Service → Repository → Entity)
- **Frontend**: Component-Based Architecture with Context API
- **Communication**: RESTful API with JSON payloads

### Component Flow

```
┌─────────────────────────────────────────────────────────────────┐
│                         FRONTEND (React)                         │
├─────────────────────────────────────────────────────────────────┤
│  Pages → Components → Services → Axios Interceptor              │
│             ↓                         ↓                          │
│        AuthContext              API (Axios)                      │
│             ↓                         ↓                          │
│      LocalStorage              HTTP Requests                     │
└─────────────────────────────────────────────────────────────────┘
                            ↓ REST API ↓
┌─────────────────────────────────────────────────────────────────┐
│                       BACKEND (Spring Boot)                      │
├─────────────────────────────────────────────────────────────────┤
│  JwtFilter → SecurityConfig → Controllers → Services →          │
│                                   ↓                              │
│                              Repositories                        │
│                                   ↓                              │
│                            JPA/Hibernate                         │
└─────────────────────────────────────────────────────────────────┘
                            ↓ JDBC ↓
┌─────────────────────────────────────────────────────────────────┐
│                          MySQL Database                          │
└─────────────────────────────────────────────────────────────────┘
```

---

## 🗄️ Database Schema

### Tables

#### 1. **users**
| Column      | Type         | Constraints                    |
|-------------|--------------|--------------------------------|
| id          | BIGINT       | PRIMARY KEY, AUTO_INCREMENT    |
| username    | VARCHAR(255) | NOT NULL, UNIQUE               |
| email       | VARCHAR(255) | NOT NULL, UNIQUE               |
| password    | VARCHAR(255) | NOT NULL (BCrypt encrypted)    |
| role        | VARCHAR(50)  | NOT NULL (ROLE_STUDENT/ADMIN)  |
| is_active   | BOOLEAN      | NOT NULL, DEFAULT TRUE         |
| created_at  | DATETIME     | NOT NULL                       |

#### 2. **students**
| Column        | Type          | Constraints                        |
|---------------|---------------|------------------------------------|
| id            | BIGINT        | PRIMARY KEY, AUTO_INCREMENT        |
| user_id       | BIGINT        | FOREIGN KEY (users), UNIQUE        |
| name          | VARCHAR(255)  | NOT NULL                           |
| tenth_marks   | DOUBLE        | NOT NULL                           |
| twelfth_marks | DOUBLE        | NOT NULL                           |
| cgpa          | DOUBLE        | NOT NULL                           |
| annual_income | DECIMAL(19,2) | NOT NULL                           |
| category      | VARCHAR(100)  | NOT NULL                           |
| disability    | BOOLEAN       | DEFAULT FALSE                      |
| sports        | BOOLEAN       | DEFAULT FALSE                      |
| ex_service    | BOOLEAN       | DEFAULT FALSE                      |

#### 3. **scholarships**
| Column                  | Type          | Constraints                    |
|-------------------------|---------------|--------------------------------|
| id                      | BIGINT        | PRIMARY KEY, AUTO_INCREMENT    |
| title                   | VARCHAR(255)  | NOT NULL                       |
| name                    | VARCHAR(255)  | NOT NULL                       |
| description             | VARCHAR(1000) |                                |
| min_cgpa                | DOUBLE        |                                |
| max_income              | DECIMAL(19,2) |                                |
| category                | VARCHAR(100)  |                                |
| amount                  | DECIMAL(19,2) | NOT NULL                       |
| deadline                | DATE          | NOT NULL                       |
| application_deadline    | DATE          | NOT NULL                       |
| application_start_date  | DATE          | DEFAULT CURRENT_DATE           |
| created_by_id           | BIGINT        | FOREIGN KEY (users)            |
| award_count             | INT           | NOT NULL, DEFAULT 0            |
| provider                | VARCHAR(255)  | NOT NULL, DEFAULT 'System Admin' |
| created_at              | DATETIME      | NOT NULL                       |

#### 4. **applications**
| Column         | Type         | Constraints                              |
|----------------|--------------|------------------------------------------|
| id             | BIGINT       | PRIMARY KEY, AUTO_INCREMENT              |
| student_id     | BIGINT       | FOREIGN KEY (students)                   |
| scholarship_id | BIGINT       | FOREIGN KEY (scholarships)               |
| status         | VARCHAR(20)  | NOT NULL, DEFAULT 'PENDING'              |
| applied_date   | DATE         |                                          |
| created_at     | DATETIME     | NOT NULL                                 |
| **UNIQUE**     |              | (student_id, scholarship_id)             |

**Status Enum**: PENDING, APPROVED, REJECTED

#### 5. **notifications**
| Column      | Type         | Constraints                    |
|-------------|--------------|--------------------------------|
| id          | BIGINT       | PRIMARY KEY, AUTO_INCREMENT    |
| user_id     | BIGINT       | FOREIGN KEY (users), NOT NULL  |
| message     | VARCHAR(500) |                                |
| is_read     | BOOLEAN      | DEFAULT FALSE                  |
| created_at  | DATETIME     | NOT NULL                       |

### Entity Relationships

```
users (1) ←→ (1) students
users (1) ←→ (N) scholarships (created_by)
users (1) ←→ (N) notifications
students (1) ←→ (N) applications
scholarships (1) ←→ (N) applications
```

---

## 🔌 API Endpoints

### Base URL
```
http://localhost:8080
```

### 1. Authentication Endpoints

#### Register
```
POST /auth/register
Content-Type: application/json

Request Body:
{
  "username": "john_doe",
  "email": "john@example.com",
  "password": "password123",
  "role": "STUDENT" // or "ADMIN"
}

Response: 200 OK
{
  "success": true,
  "message": "User registered successfully",
  "data": null
}
```

#### Login
```
POST /auth/login
Content-Type: application/json

Request Body:
{
  "username": "john_doe",
  "password": "password123"
}

Response: 200 OK
{
  "success": true,
  "message": "Login successful",
  "data": "eyJhbGciOiJIUzI1NiJ9..." // JWT token
}
```

### 2. Scholarship Endpoints

#### Get All Scholarships (Public)
```
GET /scholarships?page=0&size=10

Response: 200 OK
{
  "success": true,
  "message": "Fetched successfully",
  "data": {
    "content": [...],
    "totalPages": 5,
    "totalElements": 50
  }
}
```

#### Create Scholarship (Admin)
```
POST /scholarships
Authorization: Bearer {token}
Content-Type: application/json

Request Body:
{
  "title": "Merit Scholarship",
  "description": "For top performers",
  "minCgpa": 8.0,
  "maxIncome": 500000,
  "category": "General",
  "amount": 50000,
  "deadline": "2026-12-31"
}

Response: 200 OK
{
  "success": true,
  "message": "Scholarship created successfully",
  "data": { ... }
}
```

#### Delete Scholarship (Admin)
```
DELETE /scholarships/{id}
Authorization: Bearer {token}

Response: 200 OK
{
  "success": true,
  "message": "Scholarship deleted successfully",
  "data": null
}
```

#### Get Eligible Scholarships (Student)
```
GET /scholarships/eligible
Authorization: Bearer {token}

Response: 200 OK
{
  "success": true,
  "message": "Fetched eligible successfully",
  "data": [...]
}
```

### 3. Student Profile Endpoints

#### Create/Update Profile (Student)
```
POST /profile
Authorization: Bearer {token}
Content-Type: application/json

Request Body:
{
  "name": "John Doe",
  "tenthMarks": 85.5,
  "twelfthMarks": 88.0,
  "cgpa": 8.5,
  "annualIncome": 300000,
  "category": "General",
  "disability": false,
  "sports": true,
  "exService": false
}

Response: 200 OK
{
  "success": true,
  "message": "Profile saved successfully",
  "data": { ... }
}
```

#### Get Profile (Student)
```
GET /profile
Authorization: Bearer {token}

Response: 200 OK
{
  "success": true,
  "message": "Profile fetched successfully",
  "data": { ... }
}
```

### 4. Application Endpoints

#### Apply for Scholarship (Student)
```
POST /applications/apply/{scholarshipId}
Authorization: Bearer {token}

Response: 200 OK
{
  "success": true,
  "message": "Applied successfully",
  "data": { ... }
}
```

#### Get My Applications (Student)
```
GET /applications/my
Authorization: Bearer {token}

Response: 200 OK
{
  "success": true,
  "message": "Fetched successfully",
  "data": [...]
}
```

#### Get All Applications (Admin)
```
GET /applications/all?page=0&size=10
Authorization: Bearer {token}

Response: 200 OK
{
  "success": true,
  "message": "Fetched all successfully",
  "data": {
    "content": [...],
    "totalPages": 3
  }
}
```

#### Update Application Status (Admin)
```
PUT /applications/status/{applicationId}?status=APPROVED
Authorization: Bearer {token}

Response: 200 OK
{
  "success": true,
  "message": "Status updated successfully",
  "data": { ... }
}
```

### 5. Notification Endpoints

#### Get My Notifications
```
GET /notifications/my
Authorization: Bearer {token}

Response: 200 OK
{
  "success": true,
  "message": "Notifications fetched successfully",
  "data": [...]
}
```

#### Mark Notification as Read
```
PUT /notifications/read/{id}
Authorization: Bearer {token}

Response: 200 OK
{
  "success": true,
  "message": "Notification marked as read successfully",
  "data": null
}
```

---

## 🔒 Security Implementation

### JWT Authentication Flow

1. **User Login**: 
   - User submits credentials to `/auth/login`
   - Backend validates credentials
   - Generates JWT token with username and role claims
   - Token returned to client

2. **Token Storage**:
   - Frontend stores token in localStorage
   - Token included in Authorization header for all protected requests

3. **Request Authentication**:
   - JwtFilter intercepts all requests
   - Extracts token from Authorization header
   - Validates token signature and expiration
   - Sets authentication in SecurityContext

4. **Authorization**:
   - SecurityConfig defines role-based access rules
   - Spring Security checks user authorities
   - Access granted/denied based on role

### Security Features

- **Password Encryption**: BCrypt with salt
- **Stateless Sessions**: No server-side session storage
- **Token Expiration**: 24-hour validity
- **CORS Configuration**: Only allows localhost:3000
- **Role-Based Access**: Granular endpoint protection
- **Auto-Logout**: Frontend removes token on 401 response

### Endpoint Security Matrix

| Endpoint Pattern           | Public | Student | Admin |
|----------------------------|--------|---------|-------|
| /auth/**                   | ✓      | ✓       | ✓     |
| GET /scholarships          | ✓      | ✓       | ✓     |
| POST /scholarships         |        |         | ✓     |
| DELETE /scholarships/{id}  |        |         | ✓     |
| /profile                   |        | ✓       |       |
| /scholarships/eligible     |        | ✓       |       |
| /applications/apply/**     |        | ✓       |       |
| /applications/my           |        | ✓       |       |
| /applications/all          |        |         | ✓     |
| /applications/status/**    |        |         | ✓     |
| /notifications/my          |        | ✓       | ✓     |

---

## 👥 User Roles & Permissions

### ROLE_STUDENT

**Capabilities:**
- ✅ Create and update personal profile
- ✅ View all available scholarships
- ✅ View scholarships they are eligible for
- ✅ Apply for scholarships (one application per scholarship)
- ✅ Track their own applications
- ✅ View their notifications
- ✅ Mark notifications as read

**Restrictions:**
- ❌ Cannot create or delete scholarships
- ❌ Cannot view other students' profiles or applications
- ❌ Cannot approve/reject applications
- ❌ Cannot access admin dashboard features

### ROLE_ADMIN

**Capabilities:**
- ✅ Create new scholarships
- ✅ Delete scholarships
- ✅ View all scholarships
- ✅ View all student applications
- ✅ Approve or reject applications
- ✅ View application statistics
- ✅ View notifications

**Restrictions:**
- ❌ Cannot create student profile
- ❌ Cannot apply for scholarships
- ❌ Cannot view eligible scholarships (no profile)

---

## 📊 Key Business Logic

### Eligibility Calculation
Students are eligible for a scholarship if:
1. Profile is complete (all required fields filled)
2. Student's CGPA ≥ Scholarship's minimum CGPA (if specified)
3. Student's annual income ≤ Scholarship's maximum income (if specified)
4. Student's category matches scholarship category (if specified)
5. Current date is before the application deadline

### Application Rules
- **One Application Per Scholarship**: Database constraint prevents duplicate applications
- **Profile Required**: Students must complete profile before applying
- **Status Workflow**: PENDING → APPROVED/REJECTED (one-way, no reversion)

### Notification Triggers
- New scholarship created
- Application submitted
- Application status changed (approved/rejected)
- Approaching deadlines (can be implemented)

---

## 🎨 UI Design Principles

### Color Scheme
- **Primary**: Blue gradient (#6366f1, #0ea5e9)
- **Success**: Green (#22c55e)
- **Warning**: Orange (#f59e0b)
- **Danger**: Red (#ef4444)
- **Text**: Dark gray (#1f2937)
- **Background**: Light (#f9fafb, #ffffff)

### Typography
- **Headings**: Bold, larger sizes
- **Body**: Regular weight, readable sizes
- **Labels**: Semi-bold, smaller sizes

### Layout
- **Sidebar-Main Layout**: Fixed sidebar, scrollable main content
- **Card-Based**: Information grouped in cards
- **Tables**: Hover effects, alternating row backgrounds
- **Forms**: Floating labels, validation feedback

---

## 🚀 Running the Application

### Backend Setup
```bash
# Navigate to backend directory
cd Scholarship_Portal_for_Students-main

# Run with Maven
./mvnw spring-boot:run

# Or on Windows
mvnw.cmd spring-boot:run
```

Backend runs on: `http://localhost:8080`

### Frontend Setup
```bash
# Navigate to frontend directory
cd scholarship-portal-frontend

# Install dependencies
npm install

# Start development server
npm start
```

Frontend runs on: `http://localhost:3000`

### Database Setup
1. Create MySQL database: `scholarship_db`
2. Update credentials in `application.properties`
3. Tables are auto-created by Hibernate

---

## 📁 Project Structure

### Backend
```
Scholarship_Portal_for_Students-main/
├── src/main/java/com/scholarship/scholarshipportal/
│   ├── config/              # Security, JWT configuration
│   ├── controller/          # REST controllers
│   ├── dto/                 # Data Transfer Objects
│   ├── entity/              # JPA entities
│   ├── exception/           # Custom exceptions
│   ├── repository/          # JPA repositories
│   ├── security/            # JWT filter
│   ├── service/             # Business logic
│   └── util/                # Utility classes
├── src/main/resources/
│   ├── application.properties  # Configuration
│   └── data.sql                # Initial data
└── pom.xml                      # Maven dependencies
```

### Frontend
```
scholarship-portal-frontend/
├── public/                  # Static assets
├── src/
│   ├── components/          # Reusable components
│   │   ├── AdminRoute.jsx
│   │   ├── Loader.jsx
│   │   ├── Navbar.jsx
│   │   ├── ProtectedRoute.jsx
│   │   ├── Sidebar.jsx
│   │   └── StudentRoute.jsx
│   ├── context/             # React Context
│   │   └── AuthContext.jsx
│   ├── pages/               # Page components
│   │   ├── AdminPanel.jsx
│   │   ├── ApplicationsManagement.jsx
│   │   ├── Dashboard.jsx
│   │   ├── EligibleScholarships.jsx
│   │   ├── Login.jsx
│   │   ├── MyApplications.jsx
│   │   ├── NotFound.jsx
│   │   ├── Notifications.jsx
│   │   ├── Profile.jsx
│   │   ├── Register.jsx
│   │   └── Scholarships.jsx
│   ├── services/            # API service layer
│   │   ├── api.js
│   │   ├── applicationService.js
│   │   ├── authService.js
│   │   ├── notificationService.js
│   │   ├── scholarshipService.js
│   │   └── studentService.js
│   ├── utils/               # Utility functions
│   │   └── jwtDecode.js
│   ├── App.js               # Main app component
│   ├── App.css              # Global styles
│   └── index.js             # Entry point
└── package.json             # NPM dependencies
```

---

## 🔧 Configuration Files

### application.properties
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/scholarship_db
spring.datasource.username=root
spring.datasource.password=Hari@2006
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### package.json (Frontend)
```json
{
  "name": "scholarship-portal-frontend",
  "version": "0.1.0",
  "dependencies": {
    "react": "^19.2.4",
    "react-bootstrap": "^2.10.10",
    "axios": "^1.13.6",
    "react-router-dom": "^7.13.1",
    "react-toastify": "^11.0.5"
  }
}
```

---

## 📝 Future Enhancements (Recommendations)

1. **Email Notifications**: Send email alerts for application status changes
2. **Document Upload**: Allow students to upload supporting documents
3. **Advanced Search**: Filter scholarships by multiple criteria
4. **Analytics Dashboard**: Visualize application trends and statistics
5. **Deadline Reminders**: Automated notifications for approaching deadlines
6. **Admin User Management**: CRUD operations for user accounts
7. **Application History**: Track all status changes with timestamps
8. **Multi-Language Support**: Internationalization (i18n)
9. **Dark Mode**: Theme toggle for user preference
10. **Mobile App**: React Native version for mobile devices
11. **Payment Integration**: Track scholarship disbursements
12. **Reporting Module**: Generate PDF reports for applications
13. **Chat Support**: Real-time support system
14. **Profile Picture**: Upload and display user avatars
15. **Advanced Eligibility**: Support for more complex eligibility rules

---

## 📄 License & Credits

**Developed By**: Scholarship Portal Team  
**Version**: 1.0.0  
**Last Updated**: March 2, 2026  

---

## 📞 Support

For any queries or issues, please contact the development team.

---

**End of Documentation**
