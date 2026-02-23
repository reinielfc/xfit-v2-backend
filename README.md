# XFit v2 Backend

Backend service for **XFit**, a fitness coaching platform by [xfitness.coach](https://xfitness.coach). Built with Spring Boot and Java.

## Tech Stack

- **Java 11**
- **Spring Boot 2.7.0**
  - Spring Data JPA — database persistence
  - Spring Data REST — auto-exposed RESTful endpoints
  - Thymeleaf — server-side templating
- **H2 Database** — embedded relational database (runtime)
- **Lombok** — boilerplate reduction
- **Maven** — build & dependency management (wrapper included)

### Frontend (submodule)

- **React 18** with **TypeScript 4.7**
- **Mantine 4** — UI component library
- **Create React App** (react-scripts 5)

## Project Structure

```
src/
├── main/
│   ├── frontend/          # Frontend submodule (github.com/reinielfc/xfit-v2-frontend)
│   ├── java/
│   │   └── coach/xfitness/xfit/
│   │       └── XfitApplication.java
│   └── resources/
│       └── application.yml
└── test/
    └── java/
        └── coach/xfitness/xfit/
            └── XfitApplicationTests.java
```

## Prerequisites

- **JDK 11** or higher
- **Node.js** and **npm** (for the frontend submodule)
- **Git** (with access to the frontend submodule repository)

## Getting Started

### Clone the repository

```bash
git clone --recurse-submodules <repository-url>
cd xfit-v2-backend
```

If you already cloned without submodules, initialize them with:

```bash
git submodule update --init --recursive
```

### Build

```bash
./mvnw clean package
```

### Run

```bash
./mvnw spring-boot:run
```

The application will start on the default port (`8080`).

### Frontend Development

```bash
cd src/main/frontend
npm install
npm start
```

The frontend dev server will start on port `3000` by default.

Other available scripts:

```bash
npm test          # run tests
npm run build     # production build
```

### Run Tests

```bash
./mvnw test
```

## Configuration

Application configuration is managed in `src/main/resources/application.yml`. The file is currently empty — Spring Boot defaults apply.

## License

All rights reserved.
