# 🚀 SahayAI – AI-Powered Government Scheme Recommendation Platform

> Helping citizens discover relevant government welfare schemes through intelligent profile-based recommendations and AI-generated explanations.

---

## 📌 Project Overview

SahayAI is an AI-powered web application that simplifies the process of finding government welfare schemes.

Users create their profile by providing details such as age, income, occupation, education, category, and other relevant information. The application identifies suitable government schemes based on the user's profile and uses AI to generate personalized explanations describing why each scheme is recommended.

The objective is to make government welfare information more accessible, understandable, and easier to explore.

---

# 🎯 Problem Statement

Many citizens are unaware of the government welfare schemes they are eligible for.

Existing portals often require users to manually browse numerous schemes, making the process confusing and time-consuming.

As a result:

- Eligible citizens may miss important benefits.
- Understanding eligibility criteria can be difficult.
- Finding relevant schemes requires significant effort.

---

# 💡 Solution

SahayAI provides a simple and intelligent solution by:

- Collecting user profile information.
- Matching user details with relevant government schemes.
- Using AI to explain why each recommended scheme matches the user's profile.
- Providing official scheme links for further information.

This reduces the effort required to discover suitable welfare schemes and improves accessibility.

---

# 🤖 AI at the Core

Artificial Intelligence is a central part of SahayAI.

The application first identifies relevant schemes based on the user's profile. It then uses a Large Language Model (LLM) through the Groq API to generate clear, personalized explanations describing why each recommended scheme is suitable for the user.

This makes recommendations more transparent and easier to understand.

---

# ✨ Features

- 🔐 Secure User Registration & Login (JWT Authentication)
- 👤 User Profile Management
- 🤖 AI-Powered Recommendation Explanations
- 📋 Personalized Government Scheme Recommendations
- 📄 Official Government Scheme Links
- 🕒 Recommendation History
- 📱 Responsive User Interface

---

# 🏗️ System Architecture

```
                React Frontend
                       │
                       │ REST API
                       ▼
              Spring Boot Backend
                       │
        ┌──────────────┴──────────────┐
        ▼                             ▼
 PostgreSQL Database           Groq AI API
```

---

# 🛠️ Tech Stack

## Frontend

- React.js
- Vite
- React Router
- Axios
- Bootstrap
- CSS3

## Backend

- Java 21
- Spring Boot
- Spring Security
- JWT Authentication
- Spring Data JPA
- Hibernate

## Database

- PostgreSQL

## AI

- Groq API
- Large Language Model (LLM)

## Tools

- Maven
- Postman
- Git
- GitHub
- VS Code
- IntelliJ IDEA

---

# 📂 Project Structure

```
Hackathon_SahayAI
│
├── sahayai-backend
│
└── sahayai-frontend
```

---

# ⚙️ Installation

## Clone Repository

```bash
git clone https://github.com/preetikotabagi/SahayAI.git
```

---

## Backend

```bash
cd sahayai-backend
```

Configure your PostgreSQL database credentials inside:

```
application.properties
```

Run:

```bash
mvn spring-boot:run
```

---

## Frontend

```bash
cd sahayai-frontend
npm install
npm run dev
```

---

# 📸 Screenshots

*(Add screenshots after deployment.)*

- Home Page
- Login Page
- User Profile
- Recommendations Page

---

# 🌐 Live Demo

**Coming Soon**

*(Update this section after deployment.)*

---

# 🎥 Demo Video

**Coming Soon**

*(Add your demo video link before final submission.)*

---

# 🔮 Future Enhancements

- Multilingual support
- Voice-based interaction
- Mobile application
- Additional recommendation filters
- Enhanced AI assistance

---

# 👩‍💻 Developer

**Preeti Rajkumar Kotabagi**

Computer Science Engineering

KLE Technological University

---

# 🙏 Acknowledgements

- Spring Boot
- React
- PostgreSQL
- Groq AI
- Open Source Community

---

# 📄 License

This project was developed for educational and hackathon purposes.
