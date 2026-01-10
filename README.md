# Appium eCommerce Test Automation Framework

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Appium](https://img.shields.io/badge/Appium-663399?style=for-the-badge&logo=appium&logoColor=white)
![TestNG](https://img.shields.io/badge/TestNG-FF6C37?style=for-the-badge&logo=testing-library&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)

## 📋 Table of Contents
- [Overview](#overview)
- [Features](#features)
- [Technologies Used](#technologies-used)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Project Structure](#project-structure)
- [Configuration](#configuration)
- [Running Tests](#running-tests)
- [Test Reports](#test-reports)
- [Best Practices](#best-practices)
- [Troubleshooting](#troubleshooting)

## 🎯 Overview

This is an end-to-end test automation framework for a native Android eCommerce application using Appium. The framework is designed with scalability in mind, allowing easy extension to support iOS testing in the future.

The framework follows industry-standard design patterns and best practices to ensure maintainable, reusable, and robust test automation code.

## ✨ Features

- **Cross-Platform Ready**: Built with architecture to support both Android and iOS platforms
- **Page Factory Design Pattern**: Implements Page Object Model using Page Factory for better code organization and maintenance
- **Data-Driven Testing**: Utilizes TestNG DataProvider for parameterized test execution
- **Multiple Test Suites**: Separate Smoke and Regression test suites for flexible test execution
- **Comprehensive Reporting**: Integration with Extent Reports for detailed HTML test reports with screenshots
- **Maven Profiles**: Configured Maven profiles for easy test suite management
- **CI/CD Ready**: Jenkins integration support with configurable IP addresses
- **Parallel Execution**: TestNG configuration for parallel test execution capabilities

## 🛠️ Technologies Used

| Technology | Purpose |
|------------|---------|
| **Java** | Programming language |
| **Appium** | Mobile automation framework |
| **TestNG** | Testing framework |
| **Maven** | Build automation and dependency management |
| **Extent Reports** | Test reporting framework |
| **Page Factory** | Design pattern implementation |
| **Eclipse IDE** | Development environment |

## 📦 Prerequisites

Before running the tests, ensure you have the following installed:

- **Java JDK** (version 8 or higher)
  
  **Linux/Mac:**
  ```bash
  java -version
  ```
  
  **Windows (Command Prompt):**
  ```cmd
  java -version
  ```

- **Maven** (version 3.6 or higher)
  
  **Linux/Mac:**
  ```bash
  mvn -version
  ```
  
  **Windows (Command Prompt):**
  ```cmd
  mvn -version
  ```

- **Node.js and npm** (for Appium)
  
  **Linux/Mac:**
  ```bash
  node -v
  npm -v
  ```
  
  **Windows (Command Prompt):**
  ```cmd
  node -v
  npm -v
  ```

- **Appium Server** (version 2.0 or higher)
  
  **Linux/Mac:**
  ```bash
  npm install -g appium
  appium -v
  ```
  
  **Windows (Command Prompt):**
  ```cmd
  npm install -g appium
  appium -v
  ```

- **Android SDK** and **Android Studio**
  - Set `ANDROID_HOME` environment variable
    
- **Appium Drivers**
  
  **Linux/Mac:**
  ```bash
  appium driver install uiautomator2
  ```
  
  **Windows (Command Prompt):**
  ```cmd
  appium driver install uiautomator2
  ```

- **Eclipse IDE** (or any Java IDE)

## 🚀 Installation

1. **Clone the repository**
   
   **Linux/Mac:**
   ```bash
   git clone https://github.com/AhmedAzab96/Appium-eCommerce.git
   cd Appium-eCommerce
   ```
   
   **Windows (Command Prompt):**
   ```cmd
   git clone https://github.com/AhmedAzab96/Appium-eCommerce.git
   cd Appium-eCommerce
   ```
   
   **Windows (PowerShell):**
   ```powershell
   git clone https://github.com/AhmedAzab96/Appium-eCommerce.git
   Set-Location Appium-eCommerce
   ```

2. **Install Maven dependencies**
 

3. **Make Appium command globally accessible (if not already)**
   
   If you installed Appium locally and the `appium` command is not recognized, you need to add it to your PATH.

   After setting the PATH, close and reopen your terminal, then verify:
   
   **Linux/Mac:**
   ```bash
   appium -v
   ```
   
   **Windows (Command Prompt):**
   ```cmd
   appium -v
   ```

4. **Start Appium Server**
   
   **Linux/Mac:**
   ```bash
   appium
   ```
   
   **Windows (Command Prompt):**
   ```cmd
   appium
   ```
   
   Or start Appium Desktop/Inspector GUI

5. **Connect Android Device/Emulator**
   - Connect physical device via USB with Developer Options enabled
   - OR start an Android emulator
   
   Verify device connection:
   
   **Linux/Mac:**
   ```bash
   adb devices
   ```
   
   **Windows (Command Prompt):**
   ```cmd
   adb devices
   ```

## 📁 Project Structure

```
Appium-eCommerce/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── [Page Objects & Utilities]
│   │
│   └── test/
│       └── java/
│           └── [Test Classes]
│
├── testNGSuites/
│   ├── Smoke.xml          # Smoke test suite configuration
│   └── Regression.xml     # Regression test suite configuration
│
├── pom.xml                # Maven configuration with test profiles
│
├── .gitignore
│
└── README.md
```

## ⚙️ Configuration

### TestNG XML Configuration
The framework includes two pre-configured test suites located in the `testNGSuites/` directory:

- **Smoke.xml**: Contains critical test cases for quick validation
- **Regression.xml**: Contains comprehensive test coverage

### Maven Profiles
Two Maven profiles are configured in `pom.xml`:
- `Smoke`: Executes smoke test suite
- `Regression`: Executes regression test suite


## 🏃 Running Tests

### Local Execution

#### Run Smoke Tests
Navigate to the project directory and execute:

**Linux/Mac:**
```bash
mvn test -PSmoke
```

**Windows (Command Prompt):**
```cmd
mvn test -PSmoke
```

#### Run Regression Tests
Navigate to the project directory and execute:

**Linux/Mac:**
```bash
mvn test -PRegression
```

**Windows (Command Prompt):**
```cmd
mvn test -PRegression
```

### Jenkins/CI Execution

When running tests on Jenkins or other CI tools, you can pass the IP address dynamically:

**Linux/Mac:**
```bash
# Smoke Tests
mvn test -PSmoke -DipAddress=192.168.1.100

# Regression Tests
mvn test -PRegression -DipAddress=192.168.1.100
```

**Windows (Command Prompt):**
```cmd
# Smoke Tests
mvn test -PSmoke -DipAddress=192.168.1.100

# Regression Tests
mvn test -PRegression -DipAddress=192.168.1.100
```

**Note**: Replace `192.168.1.100` with your actual Appium server IP address.

## 📊 Test Reports

### Extent Reports
After test execution, detailed HTML reports are generated with:
- Test execution summary
- Pass/Fail status with timestamps
- Screenshots for failed test cases
- Detailed error logs and stack traces
- Test execution trends

To view reports, open the generated HTML report file in a web browser after test execution.

### TestNG Reports
Standard TestNG reports are available in:
```
target/surefire-reports/
```

## 📝 Best Practices Implemented

- ✅ Page Object Model with Page Factory
- ✅ Data-driven testing approach
- ✅ Separation of test data from test logic
- ✅ Explicit waits for better synchronization
- ✅ Screenshot capture on test failures
- ✅ Detailed logging and reporting
- ✅ Modular and reusable code structure
- ✅ Maven profiles for test management

## 🐛 Troubleshooting

### Common Issues

**Issue**: Tests fail to start
- **Solution**: Ensure Appium server is running and device/emulator is connected

**Issue**: Element not found errors
- **Solution**: Verify element locators and add appropriate waits

**Issue**: Reports not generated
- **Solution**: Check ExtentReports configuration and file permissions

---

**Happy Testing! 🚀**