# Selenium Web Automation Framework

A robust Java-based Selenium WebDriver automation testing framework for testing BizomWeb OS application, specifically the Order Sales (OS) module. This framework follows the Page Object Model (POM) design pattern and integrates with MySQL database for data-driven testing.

## Features

- **Page Object Model (POM)**: Organized page classes for better maintainability
- **TestNG Framework**: Advanced test execution with annotations and grouping
- **ExtentReports**: Comprehensive HTML test reports with screenshots
- **Database Integration**: MySQL database connection for data-driven testing
- **WebDriverManager**: Automatic browser driver management
- **Screenshot Utility**: Automatic screenshot capture on test failures
- **Email Utility**: Test report email notifications
- **Configurable**: Property-based configuration for easy environment setup
- **Thread-Safe**: ThreadLocal WebDriver for parallel execution support

## Technology Stack

- **Java**: 22
- **Maven**: Build automation and dependency management
- **Selenium WebDriver**: 4.20.0
- **TestNG**: 7.9.0
- **ExtentReports**: 4.1.4
- **MySQL Connector**: 8.0.33
- **WebDriverManager**: 5.8.0
- **Jakarta Mail**: 2.0.1

## Project Structure

```
SeleniumAutomation/
├── src/
│   └── test/
│       ├── java/
│       │   ├── base/
│       │   │   └── BaseTest.java          # Base test class with setup/teardown
│       │   ├── listeners/
│       │   │   └── TestListener.java      # TestNG listeners
│       │   ├── pages/
│       │   │   ├── LoginPage.java         # Login page object
│       │   │   └── OrdersPage.java        # Orders page object
│       │   ├── tests/
│       │   │   └── OSTest.java            # OS module test cases
│       │   └── utilities/
│       │       ├── ConfigReader.java      # Configuration file reader
│       │       ├── DBReader.java          # Database utilities
│       │       ├── DriverFactory.java     # WebDriver factory
│       │       ├── EmailUtil.java         # Email utility
│       │       ├── ExtentReportClass.java # ExtentReports setup
│       │       ├── LoginSessionManager.java # Session management
│       │       ├── QueryHelper.java       # Database query helper
│       │       └── ScreenshotUtil.java    # Screenshot utility
│       └── resources/
│           ├── testdata.properties        # Test data configuration
│           └── sqldata.properties         # Database configuration
├── testsuite.xml                          # TestNG test suite configuration
└── pom.xml                                # Maven project configuration
```

## Prerequisites

- **Java JDK 22** or higher
- **Maven 3.6+**
- **MySQL Database** (for database-driven tests)
- **Chrome Browser** (WebDriverManager will handle driver setup)

## Setup Instructions

### 1. Clone the Repository

```bash
git clone <repository-url>
cd SeleniumAutomation
```

### 2. Configure Test Data

Update the configuration files in `src/test/resources/`:

- **testdata.properties**: Add your test data (URLs, credentials, etc.)
- **sqldata.properties**: Add your database connection details

Example `testdata.properties`:
```properties
# Application URL
BASE_URL=https://your-application-url.com

# User Credentials
UsrAdmin=admin@example.com
AdminPwd=your_password
```

Example `sqldata.properties`:
```properties
DB_SERVER=localhost:3306
DB_NAME=your_database
USER_NAME=db_user
PASSWORD=db_password
```

### 3. Build the Project

```bash
mvn clean install
```

### 4. Run Tests

#### Run all tests using TestNG suite:
```bash
mvn test
```

#### Run tests using TestNG XML file:
```bash
mvn test -DsuiteXmlFile=testsuite.xml
```

#### Run specific test class:
```bash
mvn test -Dtest=OSTest
```

#### Run specific test method:
```bash
mvn test -Dtest=OSTest#priceWithoutTaxInOrder
```

#### Run tests by group:
```bash
mvn test -Dgroups=Sanity_PR1-T9112
```

## Test Cases

The framework includes test cases for the OS (Order Sales) module, testing:

1. Price without tax field validation in Orders
2. Price without tax field validation in Sales
3. Price without tax field validation in Primary Orders
4. Price calculation validations
5. Price display when GST is disabled
6. Order placement with price without tax field

All tests are grouped under `Sanity_PR1-T9112` for easy execution.

## Reports

Test execution generates ExtentReports HTML reports with:
- Test execution status
- Test steps and logs
- Screenshots (on failure)
- Execution time
- Test grouping information

Reports are typically generated in the `test-output` directory after test execution.

## Screenshots

Screenshots are automatically captured:
- On test failures
- At critical test steps

Screenshots are stored in the `screenshots/` directory in the project root. The folder is cleaned before each test run.

## Utilities Overview

- **ConfigReader**: Reads configuration from properties files
- **DBReader**: Manages MySQL database connections and queries
- **DriverFactory**: Creates and manages WebDriver instances
- **EmailUtil**: Sends email notifications with test reports
- **ExtentReportClass**: Configures and generates ExtentReports
- **LoginSessionManager**: Manages user login sessions
- **QueryHelper**: Helper methods for database queries
- **ScreenshotUtil**: Captures and saves screenshots

## Contributing

1. Follow the Page Object Model pattern for new page classes
2. Add test cases in the appropriate test class
3. Update configuration files as needed
4. Ensure tests are properly grouped for TestNG execution
5. Add appropriate ExtentReports logging

## License

[Add your license information here]

## Author

[Add author information here]

