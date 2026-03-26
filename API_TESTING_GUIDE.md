# 🚀 API Testing Guide - Quick Reference

## 📋 Table of Contents
1. [Setup](#setup)
2. [Authentication APIs](#authentication-apis)
3. [Scholarship APIs](#scholarship-apis)
4. [Application APIs](#application-apis)
5. [Profile APIs](#profile-apis)
6. [Document APIs](#document-apis)
7. [Notification APIs](#notification-apis)
8. [Recommendation & Bookmark APIs](#recommendation--bookmark-apis)
9. [Analytics APIs](#analytics-apis)
10. [Common Error Responses](#common-error-responses)

---

## 🔧 Setup

### Base URL
```
http://localhost:8081/api
```

### Headers for Authenticated Requests
```
Content-Type: application/json
Authorization: Bearer YOUR_JWT_TOKEN_HERE
```

### Tools
- **Postman:** Import the collection
- **cURL:** Use command line
- **Swagger UI:** `http://localhost:8081/swagger-ui.html`

---

## 1️⃣ Authentication APIs

### Register New Student

**Endpoint:** `POST /auth/register`

**cURL:**
```bash
curl -X POST http://localhost:8081/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "student1",
    "password": "Student@123",
    "email": "student1@example.com",
    "fullName": "John Student",
    "role": "STUDENT"
  }'
```

**Postman:**
- Method: POST
- URL: `http://localhost:8081/api/auth/register`
- Body (raw JSON):
```json
{
  "username": "student1",
  "password": "Student@123",
  "email": "student1@example.com",
  "fullName": "John Student",
  "role": "STUDENT"
}
```

**Expected Response:**
```json
{
  "success": true,
  "message": "User registered successfully",
  "data": null
}
```

---

### Register Admin

**Body:**
```json
{
  "username": "admin1",
  "password": "Admin@123",
  "email": "admin1@example.com",
  "fullName": "Admin User",
  "role": "ADMIN"
}
```

---

### Login (Get JWT Token)

**Endpoint:** `POST /auth/login`

**cURL:**
```bash
curl -X POST http://localhost:8081/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "student1",
    "password": "Student@123"
  }'
```

**Body:**
```json
{
  "username": "student1",
  "password": "Student@123"
}
```

**Expected Response:**
```json
{
  "success": true,
  "message": "Login successful",
  "data": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJzdHVkZW50MSIsInJvbGUiOiJST0xFX1NUVURFTlQiLCJpYXQiOjE3MDk1NTY4NDAsImV4cCI6MTcwOTU2MDQ0MH0..."
}
```

**💡 Important:** Copy the token from `data` field and use it in subsequent requests!

---

### Test Token

Save token as environment variable:
```bash
export TOKEN="your-jwt-token-here"
```

Or in Postman:
- Go to Environment
- Add variable: `token`
- Value: (paste your JWT token)
- Use in headers as: `{{token}}`

---

## 2️⃣ Scholarship APIs

### Get All Scholarships (No Auth Required)

**Endpoint:** `GET /scholarships?page=0&size=10`

**cURL:**
```bash
curl -X GET "http://localhost:8081/api/scholarships?page=0&size=10"
```

**Expected Response:**
```json
{
  "success": true,
  "message": "Fetched successfully",
  "data": {
    "content": [
      {
        "id": 1,
        "title": "Merit Scholarship 2024",
        "description": "For academically excellent students",
        "category": "MERIT",
        "amount": 50000.0,
        "provider": "XYZ Foundation",
        "deadline": "2024-12-31",
        "minCgpa": 8.5,
        "maxIncome": 500000.0,
        "applicationLink": "https://example.com/apply"
      }
    ],
    "totalPages": 5,
    "totalElements": 50,
    "size": 10,
    "number": 0
  }
}
```

---

### Get Scholarship by ID

**Endpoint:** `GET /scholarships/{id}`

**cURL:**
```bash
curl -X GET http://localhost:8081/api/scholarships/1
```

---

### Get Eligible Scholarships (Student Only)

**Endpoint:** `GET /scholarships/eligible`

**cURL:**
```bash
curl -X GET http://localhost:8081/api/scholarships/eligible \
  -H "Authorization: Bearer $TOKEN"
```

**Postman:**
- Method: GET
- URL: `http://localhost:8081/api/scholarships/eligible`
- Headers:
  - Key: `Authorization`
  - Value: `Bearer {{token}}`

**Expected Response:**
```json
{
  "success": true,
  "message": "Fetched eligible successfully",
  "data": [
    {
      "id": 1,
      "title": "Merit Scholarship",
      "amount": 50000.0,
      "deadline": "2024-12-31",
      "eligibilityStatus": "ELIGIBLE"
    }
  ]
}
```

---

### Create Scholarship (Admin Only)

**Endpoint:** `POST /scholarships`

**cURL:**
```bash
curl -X POST http://localhost:8081/api/scholarships \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{
    "title": "Tech Excellence Scholarship 2024",
    "description": "For outstanding tech students",
    "category": "MERIT",
    "amount": 75000,
    "provider": "Tech Foundation",
    "deadline": "2024-12-31",
    "minCgpa": 7.5,
    "maxIncome": 800000,
    "eligibilityCriteria": "Minimum 7.5 CGPA in Computer Science",
    "applicationLink": "https://techfoundation.com/apply"
  }'
```

**Body:**
```json
{
  "title": "Tech Excellence Scholarship 2024",
  "description": "For outstanding tech students",
  "category": "MERIT",
  "amount": 75000,
  "provider": "Tech Foundation",
  "deadline": "2024-12-31",
  "minCgpa": 7.5,
  "maxIncome": 800000,
  "eligibilityCriteria": "Minimum 7.5 CGPA in Computer Science",
  "applicationLink": "https://techfoundation.com/apply"
}
```

---

### Delete Scholarship (Admin Only)

**Endpoint:** `DELETE /scholarships/{id}`

**cURL:**
```bash
curl -X DELETE http://localhost:8081/api/scholarships/1 \
  -H "Authorization: Bearer $TOKEN"
```

---

## 3️⃣ Application APIs

### Apply for Scholarship (Student Only)

**Endpoint:** `POST /applications/apply/{scholarshipId}`

**cURL:**
```bash
curl -X POST http://localhost:8081/api/applications/apply/1 \
  -H "Authorization: Bearer $TOKEN"
```

**Postman:**
- Method: POST
- URL: `http://localhost:8081/api/applications/apply/1`
- Headers: Authorization Bearer token
- No body needed

**Expected Response:**
```json
{
  "success": true,
  "message": "Applied successfully",
  "data": {
    "id": 1,
    "scholarshipId": 1,
    "scholarshipTitle": "Merit Scholarship",
    "status": "SUBMITTED",
    "appliedDate": "2024-03-04T10:30:00"
  }
}
```

---

### Get My Applications (Student Only)

**Endpoint:** `GET /applications/my`

**cURL:**
```bash
curl -X GET http://localhost:8081/api/applications/my \
  -H "Authorization: Bearer $TOKEN"
```

**Expected Response:**
```json
{
  "success": true,
  "message": "Fetched successfully",
  "data": [
    {
      "id": 1,
      "scholarship": {
        "id": 1,
        "title": "Merit Scholarship",
        "amount": 50000.0
      },
      "status": "SUBMITTED",
      "appliedDate": "2024-03-04T10:30:00",
      "remarks": null
    }
  ]
}
```

---

### Get All Applications (Admin Only)

**Endpoint:** `GET /applications/all?page=0&size=10`

**cURL:**
```bash
curl -X GET "http://localhost:8081/api/applications/all?page=0&size=10" \
  -H "Authorization: Bearer $TOKEN"
```

---

## 4️⃣ Profile APIs

### Create/Update Profile (Student Only)

**Endpoint:** `POST /profile`

**cURL:**
```bash
curl -X POST http://localhost:8081/api/profile \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{
    "fullName": "John Doe",
    "email": "john@example.com",
    "phone": "9876543210",
    "dateOfBirth": "2000-01-15",
    "gender": "MALE",
    "category": "GENERAL",
    "cgpa": 8.5,
    "annualIncome": 400000,
    "course": "B.Tech Computer Science",
    "year": 3,
    "institution": "ABC Engineering College",
    "state": "Maharashtra",
    "city": "Mumbai"
  }'
```

**Body:**
```json
{
  "fullName": "John Doe",
  "email": "john@example.com",
  "phone": "9876543210",
  "dateOfBirth": "2000-01-15",
  "gender": "MALE",
  "category": "GENERAL",
  "cgpa": 8.5,
  "annualIncome": 400000,
  "course": "B.Tech Computer Science",
  "year": 3,
  "institution": "ABC Engineering College",
  "state": "Maharashtra",
  "city": "Mumbai"
}
```

---

### Get Profile (Student Only)

**Endpoint:** `GET /profile`

**cURL:**
```bash
curl -X GET http://localhost:8081/api/profile \
  -H "Authorization: Bearer $TOKEN"
```

---

### Get Profile Strength (Student Only)

**Endpoint:** `GET /profile/strength`

**cURL:**
```bash
curl -X GET http://localhost:8081/api/profile/strength \
  -H "Authorization: Bearer $TOKEN"
```

**Expected Response:**
```json
{
  "success": true,
  "message": "Profile strength calculated",
  "data": {
    "overallScore": 85,
    "completionPercentage": 90,
    "missingFields": ["phone"],
    "strengths": ["High CGPA", "Complete education details"]
  }
}
```

---

## 5️⃣ Document APIs

### Upload Document (Student Only)

**Endpoint:** `POST /documents/upload`

**cURL:**
```bash
curl -X POST http://localhost:8081/api/documents/upload \
  -H "Authorization: Bearer $TOKEN" \
  -F "file=@/path/to/document.pdf" \
  -F "documentType=INCOME_CERTIFICATE"
```

**Postman:**
- Method: POST
- URL: `http://localhost:8081/api/documents/upload`
- Headers: Authorization Bearer token
- Body: form-data
  - Key: `file` (Type: File) - Select file
  - Key: `documentType` (Type: Text) - Value: `INCOME_CERTIFICATE`

**Document Types:**
- `ID_PROOF`
- `INCOME_CERTIFICATE`
- `MARKSHEET`
- `OTHER`

**Expected Response:**
```json
{
  "success": true,
  "message": "Document uploaded successfully",
  "data": {
    "id": 1,
    "fileName": "income_certificate.pdf",
    "documentType": "INCOME_CERTIFICATE",
    "fileSize": 245678,
    "message": "File uploaded successfully"
  }
}
```

---

### Get My Documents (Student Only)

**Endpoint:** `GET /documents/my`

**cURL:**
```bash
curl -X GET http://localhost:8081/api/documents/my \
  -H "Authorization: Bearer $TOKEN"
```

---

### Delete Document (Student Only)

**Endpoint:** `DELETE /documents/{id}`

**cURL:**
```bash
curl -X DELETE http://localhost:8081/api/documents/1 \
  -H "Authorization: Bearer $TOKEN"
```

---

## 6️⃣ Notification APIs

### Get My Notifications

**Endpoint:** `GET /notifications/my`

**cURL:**
```bash
curl -X GET http://localhost:8081/api/notifications/my \
  -H "Authorization: Bearer $TOKEN"
```

---

### Get Unread Count

**Endpoint:** `GET /notifications/unread-count`

**cURL:**
```bash
curl -X GET http://localhost:8081/api/notifications/unread-count \
  -H "Authorization: Bearer $TOKEN"
```

**Expected Response:**
```json
{
  "success": true,
  "message": "Unread count fetched successfully",
  "data": 5
}
```

---

### Mark as Read

**Endpoint:** `PUT /notifications/read/{id}`

**cURL:**
```bash
curl -X PUT http://localhost:8081/api/notifications/read/1 \
  -H "Authorization: Bearer $TOKEN"
```

---

### Mark All as Read

**Endpoint:** `PUT /notifications/read-all`

**cURL:**
```bash
curl -X PUT http://localhost:8081/api/notifications/read-all \
  -H "Authorization: Bearer $TOKEN"
```

---

### Delete Notification

**Endpoint:** `DELETE /notifications/{id}`

**cURL:**
```bash
curl -X DELETE http://localhost:8081/api/notifications/1 \
  -H "Authorization: Bearer $TOKEN"
```

---

## 7️⃣ Recommendation & Bookmark APIs

### Get Recommendations (Student Only)

**Endpoint:** `GET /student/recommendations`

**cURL:**
```bash
curl -X GET http://localhost:8081/api/student/recommendations \
  -H "Authorization: Bearer $TOKEN"
```

**Expected Response:**
```json
{
  "success": true,
  "message": "Recommendations generated successfully",
  "data": [
    {
      "scholarship": {
        "id": 1,
        "title": "Merit Scholarship",
        "amount": 50000.0
      },
      "matchScore": 95.5,
      "matchReason": "High CGPA match, Income eligible",
      "priority": "HIGH"
    }
  ]
}
```

---

### Get Top N Recommendations (Student Only)

**Endpoint:** `GET /student/recommendations/top/{limit}`

**cURL:**
```bash
curl -X GET http://localhost:8081/api/student/recommendations/top/5 \
  -H "Authorization: Bearer $TOKEN"
```

---

### Bookmark Scholarship (Student Only)

**Endpoint:** `POST /student/bookmarks/{scholarshipId}`

**cURL:**
```bash
curl -X POST http://localhost:8081/api/student/bookmarks/1 \
  -H "Authorization: Bearer $TOKEN"
```

---

### Remove Bookmark (Student Only)

**Endpoint:** `DELETE /student/bookmarks/{scholarshipId}`

**cURL:**
```bash
curl -X DELETE http://localhost:8081/api/student/bookmarks/1 \
  -H "Authorization: Bearer $TOKEN"
```

---

### Get Bookmarked Scholarships (Student Only)

**Endpoint:** `GET /student/bookmarks`

**cURL:**
```bash
curl -X GET http://localhost:8081/api/student/bookmarks \
  -H "Authorization: Bearer $TOKEN"
```

---

### Check if Bookmarked (Student Only)

**Endpoint:** `GET /student/bookmarks/check/{scholarshipId}`

**cURL:**
```bash
curl -X GET http://localhost:8081/api/student/bookmarks/check/1 \
  -H "Authorization: Bearer $TOKEN"
```

**Expected Response:**
```json
{
  "success": true,
  "message": "Bookmark status checked",
  "data": true
}
```

---

## 8️⃣ Analytics APIs

### Get Admin Analytics (Admin Only)

**Endpoint:** `GET /admin/analytics`

**cURL:**
```bash
curl -X GET http://localhost:8081/api/admin/analytics \
  -H "Authorization: Bearer $TOKEN"
```

**Expected Response:**
```json
{
  "success": true,
  "message": "Analytics retrieved successfully",
  "data": {
    "totalStudents": 1500,
    "totalScholarships": 250,
    "totalApplications": 5000,
    "approvedApplications": 1200,
    "pendingApplications": 2500,
    "rejectedApplications": 1300,
    "totalAmountDisbursed": 50000000,
    "monthlyApplicationTrends": {
      "January": 450,
      "February": 520,
      "March": 480
    },
    "categoryDistribution": {
      "MERIT": 100,
      "NEED_BASED": 80,
      "SPORTS": 40
    },
    "statusDistribution": {
      "SUBMITTED": 2500,
      "APPROVED": 1200,
      "REJECTED": 500
    }
  }
}
```

---

## 🚨 Common Error Responses

### 401 Unauthorized (No Token or Invalid Token)
```json
{
  "success": false,
  "message": "Unauthorized",
  "data": null
}
```

**Solution:** Check if token is included in header and valid.

---

### 403 Forbidden (Insufficient Permissions)
```json
{
  "success": false,
  "message": "Access Denied",
  "data": null
}
```

**Solution:** Ensure you're using the correct role (student/admin) for the endpoint.

---

### 404 Not Found
```json
{
  "success": false,
  "message": "Resource not found",
  "data": null
}
```

**Solution:** Check if the resource ID exists.

---

### 400 Bad Request (Validation Error)
```json
{
  "success": false,
  "message": "Validation failed",
  "data": {
    "username": "Username is required",
    "email": "Invalid email format"
  }
}
```

**Solution:** Check request body for missing or invalid fields.

---

### 409 Conflict (Duplicate Resource)
```json
{
  "success": false,
  "message": "Username already exists",
  "data": null
}
```

**Solution:** Use a different unique identifier.

---

## 📦 Postman Collection

### Import this JSON into Postman:

```json
{
  "info": {
    "name": "Scholarship Management System",
    "schema": "https://schema.getpostman.com/json/collection/v2.1.0/collection.json"
  },
  "item": [
    {
      "name": "Authentication",
      "item": [
        {
          "name": "Register Student",
          "request": {
            "method": "POST",
            "header": [{"key": "Content-Type", "value": "application/json"}],
            "url": "{{baseUrl}}/auth/register",
            "body": {
              "mode": "raw",
              "raw": "{\n  \"username\": \"student1\",\n  \"password\": \"Student@123\",\n  \"email\": \"student1@example.com\",\n  \"fullName\": \"John Student\",\n  \"role\": \"STUDENT\"\n}"
            }
          }
        },
        {
          "name": "Login",
          "request": {
            "method": "POST",
            "header": [{"key": "Content-Type", "value": "application/json"}],
            "url": "{{baseUrl}}/auth/login",
            "body": {
              "mode": "raw",
              "raw": "{\n  \"username\": \"student1\",\n  \"password\": \"Student@123\"\n}"
            }
          }
        }
      ]
    }
  ],
  "variable": [
    {
      "key": "baseUrl",
      "value": "http://localhost:8081/api"
    },
    {
      "key": "token",
      "value": ""
    }
  ]
}
```

---

## 🔍 Testing Checklist

### Before Presentation:

- [ ] **Test Authentication**
  - [ ] Register student works
  - [ ] Register admin works
  - [ ] Login returns valid JWT token
  - [ ] Token works in protected endpoints

- [ ] **Test Student Features**
  - [ ] Get all scholarships
  - [ ] Get scholarship details
  - [ ] Create/update profile
  - [ ] Get eligible scholarships
  - [ ] Apply for scholarship
  - [ ] Get my applications
  - [ ] Bookmark scholarship
  - [ ] Get bookmarked scholarships

- [ ] **Test Admin Features**
  - [ ] Create scholarship
  - [ ] Delete scholarship
  - [ ] Get all applications
  - [ ] Get analytics

- [ ] **Test Document Features**
  - [ ] Upload document
  - [ ] Get my documents
  - [ ] Delete document

- [ ] **Test Notifications**
  - [ ] Get my notifications
  - [ ] Mark as read
  - [ ] Get unread count

---

## 💡 Pro Tips

1. **Save Tokens:** After login, copy the token immediately
2. **Use Postman Environment:** Set `baseUrl` and `token` as variables
3. **Check Swagger:** Visit `http://localhost:8081/swagger-ui.html` for interactive testing
4. **Test in Order:** Register → Login → Create Profile → Test other features
5. **Keep Sample Data Ready:** Have at least 3-5 scholarships in database
6. **Check Database:** Verify data is being saved correctly
7. **Monitor Console:** Check backend logs for errors

---

## 🎯 Quick Test Flow

```bash
# 1. Register
curl -X POST http://localhost:8081/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"test1","password":"Test@123","email":"test@test.com","fullName":"Test User","role":"STUDENT"}'

# 2. Login and save token
TOKEN=$(curl -X POST http://localhost:8081/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"test1","password":"Test@123"}' | jq -r '.data')

# 3. Get all scholarships
curl -X GET http://localhost:8081/api/scholarships

# 4. Get profile (should be empty initially)
curl -X GET http://localhost:8081/api/profile \
  -H "Authorization: Bearer $TOKEN"

# 5. Test complete!
```

---

**Ready to test! Good luck! 🚀**
