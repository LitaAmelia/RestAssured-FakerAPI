# RestAssured-FakerAPI

## Project Overview

This project automates the FakerAPI Persons endpoint:

```http
GET /api/v2/persons
```

## Installation

Clone repository:

```bash
git clone https://github.com/LitaAmelia/RestAssured-FakerAPI.git
```

## Environment Configuration

Create a `.env` file in the project root:

```env
BASE_URL=https://fakerapi.it
```

Install dependencies:

```bash
mvn clean install
```

---

## Execute Tests

Run all tests:

```bash
mvn clean test
```

Run specific runner:

```bash
mvn test -Dtest=TestRunner
```

---

## Generate Allure Report

Generate report:

```bash
allure generate allure-results --clean
```

Open report:

```bash
allure open allure-report
```

Or serve report directly:

```bash
allure serve allure-results
```

## 🎥 Test Execution Demo

[![Watch on YouTube](https://img.youtube.com/vi/qnglbpIggS4/maxresdefault.jpg)](https://youtu.be/qnglbpIggS4)