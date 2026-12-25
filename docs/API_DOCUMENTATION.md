# Ask a Senior – Android API Documentation

## 1. API Overview

The Android application communicates with the existing Ask a Senior Express.js backend through REST APIs.

Backend technology:
- Node.js
- Express.js
- MongoDB
- Mongoose
- JSON Web Tokens (JWT)

Default backend port: 5000

Health endpoint:
GET /api/health

Android emulator development base URL:
http://10.0.2.2:5000/

Note: The emulator address connects to the development machine. Production must use the deployed HTTPS backend URL.

## 2. Authentication

Protected endpoints use the following HTTP header:

Authorization: Bearer <JWT_TOKEN>

JWT expiration: 7 days.

Registration and login return:
- token
- user

### Authentication Endpoints

| Method | Endpoint | Access | Description |
|---|---|---|---|
| POST | /api/auth/register | Public | Register a junior account |
| POST | /api/auth/login | Public | Log in |
| GET | /api/auth/me | Authenticated | Get current user and verification status |
| POST | /api/auth/verification | Authenticated junior | Request senior verification |

Registration uses multipart/form-data and requires the profilePicture field.

Registration fields:
- collegeId
- fullName
- email
- password
- academicYear
- profilePicture

New registrations receive the junior role by default.

Login uses JSON:
- email
- password

## 3. Question and Category Endpoints

All endpoints below require authentication.

| Method | Endpoint | Access | Description |
|---|---|---|---|
| GET | /api/categories | Authenticated | List categories |
| GET | /api/questions | Authenticated | List questions |
| POST | /api/questions | Junior | Create a question |
| PUT | /api/questions/:id | Question owner (junior) | Update own question |
| DELETE | /api/questions/:id | Question owner (junior) | Delete own question |
| POST | /api/questions/:id/upvote | Authenticated | Toggle an upvote |

Question creation and updates use:
- categoryId
- title
- body

## 4. Answer Endpoints

All endpoints below require authentication.

| Method | Endpoint | Access | Description |
|---|---|---|---|
| POST | /api/questions/:id/answers | Senior | Add an answer |
| PUT | /api/answers/:id | Answer owner (senior) | Update own answer |
| DELETE | /api/answers/:id | Answer owner (senior) | Delete own answer |

Answer creation and updates use the body field.

## 5. User Profile Endpoints

All endpoints below require authentication.

| Method | Endpoint | Access | Description |
|---|---|---|---|
| PUT | /api/users/me | Authenticated | Update profile |
| PUT | /api/users/me/password | Authenticated | Change password |
| DELETE | /api/users/me/picture | Admin | Remove a profile picture |

Profile updates can use multipart/form-data with the profilePicture field.

## 6. Admin Endpoints

All endpoints require authentication and the admin role.

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/admin/users | List users |
| PATCH | /api/admin/users/:id/role | Change eligible user role |
| DELETE | /api/admin/users/:id | Delete a user |
| GET | /api/admin/dashboard | Get dashboard information |
| POST | /api/admin/categories | Create a category |
| PUT | /api/admin/categories/:id | Update a category |
| DELETE | /api/admin/categories/:id | Delete a category |
| PATCH | /api/admin/verifications/:id | Decide a senior verification request |
| PATCH | /api/admin/questions/:id/pin | Pin or unpin a question |
| DELETE | /api/admin/questions/:id | Moderate a question |
| DELETE | /api/admin/answers/:id | Moderate an answer |

Category creation and updates may include an image field.

## 7. Image Upload Rules

The backend accepts:
- JPEG / JPG
- PNG
- WebP

Maximum image size: 2 MB.

Only one image is accepted per upload field.

Registration requires a profile picture. Profile and category uploads use multipart/form-data.

Uploaded files are stored by the backend in its uploads directory. The Android application must use the backend-provided image paths.

## 8. Authentication and Error Responses

Common HTTP status codes:

| Status | Meaning |
|---|---|
| 200 | Request successful |
| 201 | Resource created |
| 400 | Invalid request or validation error |
| 401 | Authentication required or invalid credentials |
| 403 | Insufficient permissions |
| 404 | Route or resource not found |
| 409 | Conflict, such as duplicate data |
| 500 | Internal server error |

Error responses commonly contain a message field.

## 9. Android Integration Notes

- Use Retrofit and OkHttp for API communication.
- Add the JWT as a Bearer token for protected requests.
- Use multipart/form-data for image uploads.
- Handle loading, success and error states.
- Respect backend role restrictions.
- Do not create a separate authentication system or database.
- Confirm actual request and response structures before implementing Kotlin data models.
- Keep the existing web frontend and backend unchanged unless a necessary change is identified and approved.

