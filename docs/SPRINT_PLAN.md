# Ask a Senior – Android Application Sprint Plan

## 1. Project Overview

Project: Ask a Senior – Android Application

Development type: Individual project

Platform: Android

Development environment: Android Studio

Programming language: Kotlin

UI framework: Jetpack Compose

Architecture: MVVM

Estimated development duration: 6–8 weeks

The Android application will provide a mobile version of the existing Ask a Senior platform. It will use the existing Express.js backend and MongoDB database.

## 2. Development Approach

The project will follow an incremental Agile-inspired sprint approach.

Each sprint will have:
- A defined objective.
- Planned tasks.
- Expected deliverables.
- Testing and review.
- Meaningful Git commits.

Development will prioritize working functionality, backend integration, usability and code quality.

## 3. Sprint Schedule

| Sprint | Duration | Main Focus |
|---|---|---|
| Sprint 0 | Week 1 | Planning and system analysis |
| Sprint 1 | Week 2 | Android setup and authentication |
| Sprint 2 | Weeks 3–4 | Dashboard and question browsing |
| Sprint 3 | Weeks 4–5 | Question and answer management |
| Sprint 4 | Week 6 | User profile and image management |
| Sprint 5 | Week 7 | Admin functionality |
| Sprint 6 | Week 8 | Integration testing and finalization |

## 4. Sprint Details

### Sprint 0 – Planning and System Analysis

Duration: Week 1

Objective:
Understand the existing web application and backend, prepare the Android development environment and document the project architecture.

Tasks:
- Inspect the Android Studio project.
- Inspect the existing backend structure.
- Study authentication and authorization.
- Review database models.
- Document API endpoints.
- Plan Android architecture.
- Define application navigation.
- Prepare the sprint roadmap.

Deliverables:
- System analysis document.
- API documentation.
- Android architecture documentation.
- Sprint plan and backlog.
- Initialized Android project and Git repository.

### Sprint 1 – Android Setup and Authentication

Duration: Week 2

Objective:
Prepare the Android application foundation and implement authentication.

Tasks:
- Configure required Android dependencies.
- Establish MVVM project structure.
- Configure Retrofit and OkHttp.
- Connect Android to the existing backend.
- Implement API authentication.
- Develop login screen.
- Develop registration screen.
- Implement secure JWT storage.
- Implement logout.
- Add role-based navigation.

Deliverables:
- Working Android project structure.
- Backend API connection.
- Login and registration.
- Secure authentication handling.
- Role-based navigation.

### Sprint 2 – Dashboard and Question Browsing

Duration: Weeks 3–4

Objective:
Allow users to browse questions and categories.

Tasks:
- Develop the dashboard.
- Implement bottom navigation.
- Retrieve categories from the backend.
- Retrieve questions from the backend.
- Display question cards.
- Implement category filtering.
- Implement question search.
- Develop question details screen.
- Display loading, empty and error states.

Deliverables:
- Functional dashboard.
- Question listing.
- Category filtering.
- Search functionality.
- Question details.

### Sprint 3 – Question and Answer Management

Duration: Weeks 4–5

Objective:
Implement the main question and answer functionality.

Tasks:
- Allow juniors to create questions.
- Allow juniors to edit their own questions.
- Allow juniors to delete their own questions.
- Allow users to upvote questions.
- Allow seniors to answer questions.
- Allow seniors to edit their own answers.
- Allow seniors to delete their own answers.
- Display edited indicators.
- Handle validation and permission errors.

Deliverables:
- Working question management.
- Working answer management.
- Upvote functionality.
- Backend-integrated CRUD operations.

### Sprint 4 – User Profile and Image Management

Duration: Week 6

Objective:
Implement profile-related functionality.

Tasks:
- Develop the profile screen.
- Display user information.
- Implement profile editing.
- Implement profile picture upload.
- Implement password changing.
- Handle image validation.
- Handle profile update errors.

Deliverables:
- Functional profile screen.
- Profile editing.
- Profile picture upload.
- Password changing.

### Sprint 5 – Admin Functionality

Duration: Week 7

Objective:
Implement administrative functionality.

Tasks:
- Develop the admin dashboard.
- Display dashboard statistics.
- View and manage users.
- Change eligible user roles.
- Delete users.
- Create, update and delete categories.
- Upload category images.
- Review senior verification requests.
- Pin and unpin questions.
- Moderate questions and answers.

Deliverables:
- Admin dashboard.
- User management.
- Category management.
- Senior verification management.
- Question and answer moderation.

### Sprint 6 – Integration Testing and Finalization

Duration: Week 8

Objective:
Test the complete application, resolve issues and prepare the final submission.

Tasks:
- Test junior functionality.
- Test senior functionality.
- Test admin functionality.
- Test authentication and authorization.
- Test API integration.
- Test image uploads.
- Test error handling.
- Check navigation and screen layouts.
- Fix identified bugs.
- Prepare APK.
- Capture screenshots.
- Complete project documentation.

Deliverables:
- Tested Android application.
- Bug fixes.
- APK build.
- Screenshots.
- Final project documentation.

## 5. Git and Branch Management Strategy

The project will use Git and GitHub for version control.

Branch strategy:
- Maintain a main branch for stable project versions.
- Create one development branch for each sprint.
- Complete and test sprint tasks on that sprint's branch.
- Merge the sprint branch into main only after review and approval.

Branch naming:
- sprint-0
- sprint-1
- sprint-2
- sprint-3
- sprint-4
- sprint-5
- sprint-6

Commit target:
- Sprint 0: 5 meaningful commits.
- Sprints 1–6: approximately 20–25 meaningful commits per sprint.

Commit messages will follow Conventional Commit style:

type(scope): short description

Examples:
- feat(auth): implement login screen
- fix(api): handle authentication errors
- docs(sprint-0): add system analysis
- test(auth): add login validation tests

Commits must represent meaningful changes. Artificial commits will not be created merely to increase the count.

Pushing changes and committing changes are separate activities. Changes may be pushed regularly during a sprint.

## 6. Testing Strategy

Testing will take place throughout development.

Testing areas:
- Authentication.
- Role-based access.
- API communication.
- Question and answer operations.
- Profile updates.
- Image uploads.
- Admin operations.
- Navigation.
- Loading and error states.

A feature will only be considered complete after its expected functionality has been tested.

## 7. Sprint Completion Criteria

A sprint is considered complete when:
- Planned core tasks are implemented.
- Features are tested.
- Important bugs are resolved or documented.
- Meaningful commits are created.
- Documentation is updated where necessary.
- The sprint work is reviewed.
- The branch is ready for an approved merge.

## 8. Project Priorities

The development priorities are:

1. Working authentication and role management.
2. Junior and senior core functionality.
3. Question and answer management.
4. Profile functionality.
5. Admin functionality.
6. Testing, stability and final documentation.

The project will prioritize a functional application over unnecessary visual complexity.

Optional improvements may be included if time permits.

