# Smart Contact Manager

[![CI](https://github.com/Elton2023/Smart-contact-manager-/actions/workflows/ci.yml/badge.svg)](https://github.com/Elton2023/Smart-contact-manager-/actions/workflows/ci.yml)
![Java](https://img.shields.io/badge/Java-17-blue)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.7-brightgreen)

A full-stack Spring Boot web application for storing and managing personal contacts, with secure authentication, password recovery via email OTP, and contact search — built with server-side rendering using Thymeleaf.

## Features

- 🔐 **Authentication** — user registration and login (Spring Security)
- 📧 **Email-based password recovery** — OTP sent via email to reset forgotten passwords
- 📇 **Contact management** — add, view, update, and delete contacts
- 🔍 **Search** — search contacts by keyword
- 📄 **Pagination** — browse contacts across pages
- 👤 **User profile & settings** — including in-app password change

## Tech Stack

- **Language:** Java 17
- **Framework:** Spring Boot 2.7 (Spring Web, Spring Security, Spring Data JPA)
- **Templating:** Thymeleaf (with Spring Security integration)
- **Database:** MySQL
- **Email:** Spring Mail (JavaMailSender) for OTP delivery
- **Testing:** JUnit 5, MockMvc, Spring Security Test, H2
- **DevOps:** Docker, Docker Compose, GitHub Actions
- **Build Tool:** Maven

## Run it

### With Docker (one command)

```bash
git clone https://github.com/Elton2023/Smart-contact-manager-.git
cd Smart-contact-manager-
docker compose up --build
```

- App: http://localhost:8080/home
- Password-reset emails land in Mailpit, a local inbox: http://localhost:8025 (no real email account needed)

### Without Docker

Requires Java 17 and MySQL on `localhost:3306`.

```bash
./mvnw spring-boot:run
```

Settings come from environment variables, with local defaults:

| Variable | Default | Purpose |
| --- | --- | --- |
| `DB_URL` | `jdbc:mysql://localhost:3306/smartcontactmanager?createDatabaseIfNotExist=true` | JDBC URL |
| `DB_USERNAME` / `DB_PASSWORD` | `root` / `root` | Database credentials |
| `MAIL_HOST` / `MAIL_PORT` | `localhost` / `1025` | SMTP server (for Gmail: `smtp.gmail.com` / `587`) |
| `MAIL_USERNAME` / `MAIL_PASSWORD` | empty | SMTP login (for Gmail, use an app password) |
| `MAIL_SMTP_AUTH` / `MAIL_STARTTLS` | `false` | Set both to `true` for Gmail |
| `MAIL_FROM` | `no-reply@smartcontactmanager.local` | Sender address |

### Tests

```bash
./mvnw test
```

Integration tests run the app on an in-memory database and check public pages, access control,
sign-up (with password hashing) and login.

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

- [ ] Add contact photo upload
- [ ] Deploy live with a demo account

