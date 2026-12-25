# Ask a Senior – Android Application Architecture

## 1. Introduction

The Ask a Senior Android application will be developed using Kotlin and Jetpack Compose.

The application will follow the Model-View-ViewModel (MVVM) architecture with a repository-based data layer.

The Android application will communicate with the existing Express.js backend and MongoDB database through REST APIs.

The existing web application and backend will remain separate from the Android frontend.

## 2. Technology Stack

| Component | Technology |
|---|---|
| Programming language | Kotlin |
| Development environment | Android Studio |
| User interface | Jetpack Compose |
| UI design system | Material 3 |
| Architecture | MVVM |
| API communication | Retrofit |
| HTTP client | OkHttp |
| Local preferences | DataStore |
| Navigation | Navigation Compose |
| Image loading | Coil |
| Backend | Node.js and Express.js |
| Database | MongoDB |
| Authentication | JSON Web Token (JWT) |

Library versions and compatibility will be checked before implementation.

## 3. Architecture Layers

### 3.1 Presentation Layer

Responsible for displaying the application interface and handling user interactions.

Components:
- Jetpack Compose screens
- Reusable UI components
- ViewModels
- Navigation

Main features:
- Login and registration
- Dashboard
- Question browsing
- Question details
- Answer management
- User profile
- Admin dashboard

### 3.2 Repository Layer

Repositories act as the connection between ViewModels and data sources.

Planned repositories:
- AuthRepository
- QuestionRepository
- AnswerRepository
- UserRepository
- AdminRepository

Responsibilities:
- Request data from API services.
- Process API responses.
- Handle errors.
- Provide data to ViewModels.

### 3.3 Data Layer

Responsible for retrieving and storing application data.

Remote data:
- Retrofit API services
- OkHttp client
- Authentication interceptor
- Request and response models

Local data:
- DataStore preferences
- Secure JWT token storage

The JWT must not be stored as plain text. A secure storage approach backed by Android Keystore will be evaluated during implementation.

## 4. Planned Package Structure

The application will use the following package structure:

com.example.askasenior/

    data/
        remote/
            ApiService.kt
            RetrofitClient.kt
            AuthInterceptor.kt
        local/
            TokenStorage.kt
        repository/
            AuthRepository.kt
            QuestionRepository.kt
            AnswerRepository.kt
            UserRepository.kt
            AdminRepository.kt
        model/
            User.kt
            Question.kt
            Answer.kt
            Category.kt

    ui/
        auth/
        home/
        questions/
        answers/
        profile/
        admin/
        components/

    navigation/
        AppNavigation.kt

    viewmodel/

    MainActivity.kt

This structure is a planned design and may be adjusted as implementation requirements become clearer.

## 5. Authentication and Authorization

The Android application will use the existing backend authentication system.

Authentication flow:
1. User enters login credentials.
2. Android sends the credentials to the backend.
3. Backend validates the credentials.
4. Backend returns a JWT and user information.
5. Android stores the token securely.
6. Protected API requests include the token in the Authorization header.
7. Backend checks authentication and user permissions.

The application supports three account roles:

- Junior
- Senior
- Admin

Navigation and available features will depend on the authenticated user's role.

The backend remains responsible for enforcing permissions.

## 6. Navigation Design

The application will use Navigation Compose.

Planned navigation destinations:

### Authentication
- Login
- Registration

### Junior
- Dashboard
- Browse Questions
- Ask Question
- Question Details
- Profile

### Senior
- Dashboard
- Browse Questions
- Question Details
- Answer Management
- Profile

### Admin
- Admin Dashboard
- Manage Users
- Manage Categories
- Manage Questions
- Manage Answers
- Senior Verification

Users should only access destinations permitted by their account role.

## 7. Backend Communication

The Android emulator will communicate with the locally running backend using:

http://10.0.2.2:5000/

The production application must use the deployed HTTPS backend URL.

Retrofit will manage REST API requests, while OkHttp will handle HTTP communication and authentication headers.

Multipart requests will be used for profile picture and category image uploads.

## 8. Error and State Management

The application should handle:

- Loading states
- Successful responses
- Empty data
- Network errors
- Authentication failures
- Validation errors
- Permission errors
- Image upload failures

ViewModels will manage UI state so that screens can display appropriate feedback.

## 9. Security Considerations

- Use HTTPS in production.
- Store JWT securely.
- Never hardcode backend secrets.
- Never expose passwords or sensitive authentication data in logs.
- Include JWT only in protected requests.
- Respect backend role permissions.
- Validate user input.
- Use backend validation as the final authority.

## 10. Design Principles

The application will follow a modern native Android design using Material 3.

Design goals:
- Clean and simple interface
- Consistent colors and typography
- Reusable UI components
- Responsive layouts
- Clear navigation
- Accessible controls
- Consistent loading and error feedback

## 11. Development Approach

Development will be completed incrementally across the planned sprints.

The architecture will be implemented gradually rather than creating every package and class during the planning sprint.

Each feature should be tested against the existing backend before being considered complete.

The existing web application and backend should not be modified unless a necessary change is identified and approved.

