# Smart Contact Manager

A full-stack Spring Boot web application for storing and managing personal contacts, with secure authentication, password recovery via email OTP, and contact search — built with server-side rendering using Thymeleaf.

## Features

- 🔐 **Authentication** — user registration and login (Spring Security)
- 📧 **Email-based password recovery** — OTP sent via email to reset forgotten passwords
- 📇 **Contact management** — add, view, update, and delete contacts
- 🔍 **Search** — search contacts by keyword
- 📄 **Pagination** — browse contacts across pages
- 👤 **User profile & settings** — including in-app password change

## Tech Stack

- **Language:** Java
- **Framework:** Spring Boot (Spring Web, Spring Security, Spring Data JPA)
- **Templating:** Thymeleaf (with Spring Security integration)
- **Database:** MySQL
- **Email:** JavaMail (for OTP delivery)
- **Build Tool:** Maven

## Getting Started

### Prerequisites

- Java JDK
- Maven
- MySQL running locally or accessible remotely
- A JavaMail-compatible email account (e.g. Gmail with an app password) for OTP emails

### Setup

1. **Clone the repo**
   ```bash
   git clone https://github.com/Elton2023/Smart-contact-manager-.git
   cd Smart-contact-manager-/SmartContactManager
   ```

2. **Configure the database and mail credentials**

   Update `src/main/resources/application.properties` with your MySQL connection details and, in the mail service class (under `pkg.servic.services`), your JavaMail credentials.

3. **Build and run**
   ```bash
   ./mvnw clean install
   ./mvnw spring-boot:run
   ```

   The app will be available at `http://localhost:8080`.

## Key Pages / Routes

| Route | Description | Auth Required |
|-------|--------------|----------------|
| `/home`, `/about`, `/signup`, `/signin` | Public landing, about, signup, and login pages | No |
| `/registered` | Handles new user registration | No |
| `/mail/verifyemail`, `/mail/sendotp` | Email verification / OTP flow for password recovery | No |
| `/user/index` | User dashboard | Yes |
| `/user/contact_form`, `/user/addContact` | Add a new contact | Yes |
| `/user/viewContacts/{page}` | Paginated list of contacts | Yes |
| `/user/{cid}/contactdetails` | View a single contact | Yes |
| `/user/update/{cid}`, `/user/updateing` | Edit a contact | Yes |
| `/user/delete/{cid}` | Delete a contact | Yes |
| `/user/profile`, `/user/settings` | Profile and account settings | Yes |
| `/user/psdotp`, `/user/changepsd` | Change password (with OTP verification) | Yes |
| `/search/{query}` | Search contacts | Yes |

## What I Learned Building This

This project was built to practice full-stack Spring Boot development with server-side rendering, including Spring Security authentication, session handling, integrating a third-party email service for OTP-based password recovery, and building a paginated, searchable CRUD interface with Thymeleaf.

## Future Improvements

- [ ] Move hardcoded mail credentials to environment variables / externalized config
- [ ] Add unit and integration tests
- [ ] Add contact photo upload
- [ ] Deploy live with a demo account

## License

MIT (or update to whatever you prefer)
