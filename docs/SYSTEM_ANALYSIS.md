# Ask a Senior – Android Application

## 1. Project Overview
Ask a Senior is an educational platform connecting junior students with senior students. Junior students can ask academic questions, and senior students can provide answers.

This project develops a native Android application for the existing Ask a Senior web platform.

## 2. Project Objectives
- Develop a modern Android application.
- Reuse the existing backend and MongoDB database.
- Provide role-based functionality for Junior, Senior and Admin users.
- Maintain secure communication between Android and the backend.

## 3. Existing System Technology
- Web frontend: React, Vite and JavaScript.
- Backend: Node.js and Express.js.
- Database: MongoDB with Mongoose.
- Authentication: JSON Web Tokens (JWT).
- Android frontend: Kotlin and Jetpack Compose.

## 4. User Roles

### Junior
- Register and log in.
- Browse and search questions.
- Filter questions by category.
- Create, edit and delete their own questions.
- View answers.
- Manage their profile.

### Senior
- Log in.
- Browse questions.
- Submit answers.
- Edit and delete their own answers.
- Manage their profile.

### Admin
- View and manage users.
- Change eligible user roles.
- Manage categories.
- Moderate questions and answers.
- Pin questions.
- Review senior verification requests.

## 5. Functional Requirements
- User registration and login.
- JWT-based authentication.
- Role-based access.
- Question browsing and category filtering.
- Question and answer management.
- Profile management and picture uploads.
- Admin management features.
- Error handling and input validation.

## 6. Non-Functional Requirements
- Modern and user-friendly interface.
- Secure token storage.
- Reliable API communication.
- Maintainable application architecture.
- Support for different Android screen sizes.
- Appropriate loading, empty and error states.

## 7. Security and Privacy
- Registration creates a Junior account by default.
- Protected API requests use Bearer token authentication.
- JWT tokens expire after seven days.
- Profile images support JPG, PNG and WebP formats, with a maximum size of 2 MB.
- Question authors' real identities must remain hidden from other users.
- Anonymous answers must not reveal the senior's identity.
- Backend role permissions must always be respected.

## 8. Project Scope
The project focuses on developing the Android frontend while reusing the existing Express.js backend and MongoDB database.

The existing web application and backend should not be unnecessarily modified.
