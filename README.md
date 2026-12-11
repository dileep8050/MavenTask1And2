# Task 02 – Maven Surefire Plugin Configuration

## 1. Objective

Configure Maven Surefire Plugin to manage TestNG test execution, support include and exclude patterns, and enable runtime browser parameterization.

## 2. Maven Surefire Plugin Configuration

Configured Maven Surefire Plugin version `3.5.2` in `pom.xml`.

### pom.xml

```xml
<build>
    <plugins>
        <plugin>
            <groupId>org.apache.maven.plugins</groupId>
            <artifactId>maven-surefire-plugin</artifactId>
            <version>3.5.2</version>
        </plugin>
    </plugins>
</build>
```

**Purpose:**
- Executes TestNG test classes during the Maven test phase.
- Identifies test classes using naming conventions.
- Supports include and exclude patterns.
- Supports TestNG execution without requiring `testng.xml`.

## 3. TestNG Test Classes

Created five TestNG test classes under:

`src/test/java/com/automation/tests`

| Test Class | Test Method |
|---|---|
| LoginTest | loginTest() |
| LogoutTest | logoutTest() |
| SearchTest | searchTest() |
| PaymentTest | paymentTest() |
| RegistrationTest | registrationTest() |

Each class contains a TestNG `@Test` method with a simple console message.

## 4. Test Execution Without testng.xml

Maven Surefire can automatically discover TestNG test classes without requiring a `testng.xml` file.

### Command

```bash
mvn clean test
```

**Execution flow:**

1. Maven executes the clean phase.
2. Surefire identifies matching test classes.
3. TestNG discovers methods annotated with `@Test`.
4. TestNG executes the test methods.
5. Surefire generates execution reports.

## 5. Maven Surefire Naming Conventions

Surefire uses naming patterns to identify test classes.

| Pattern | Example |
|---|---|
| `**/Test*.java` | TestLogin.java |
| `**/*Test.java` | LoginTest.java |
| `**/*Tests.java` | LoginTests.java |
| `**/*TestCase.java` | LoginTestCase.java |

**Wildcard explanation:**

- `*` matches any characters within a filename.
- `**` matches directories at any depth.

## 6. Including Specific Test Classes

Configured Surefire `<includes>` to execute selected test classes.

### pom.xml configuration

```xml
<configuration>
    <includes>
        <include>**/LoginTest.java</include>
        <include>**/SearchTest.java</include>
        <include>**/RegistrationTest.java</include>
    </includes>
</configuration>
```

**Execution command:**

```bash
mvn clean test
```

**Expected execution:**

- LoginTest
- SearchTest
- RegistrationTest

LogoutTest and PaymentTest are not selected.

## 7. Excluding Specific Test Classes

Configured Surefire `<excludes>` to prevent selected test classes from executing.

### pom.xml configuration

```xml
<configuration>
    <excludes>
        <exclude>**/PaymentTest.java</exclude>
        <exclude>**/LogoutTest.java</exclude>
    </excludes>
</configuration>
```

**Execution command:**

```bash
mvn clean test
```

**Expected execution:**

- LoginTest
- SearchTest
- RegistrationTest

PaymentTest and LogoutTest are excluded.

## 8. Runtime Browser Parameterization

Used Maven system properties to pass browser values at runtime.

### Maven commands

**Execute with Chrome:**

```bash
mvn clean test -Dbrowser=chrome
```

**Execute with Firefox:**

```bash
mvn clean test -Dbrowser=firefox
```

**Execute with default browser:**

```bash
mvn clean test
```

### Reading the browser property in Java

```java
String browser = System.getProperty("browser", "chrome");

System.out.println("Selected Browser: " + browser);
```

**Explanation:**

- `System.getProperty()` retrieves the browser value passed from Maven.
- `browser` is the system property name.
- `chrome` is the default value when no browser property is provided.

## 9. Selenium DriverFactory

Created `DriverFactory.java` to initialize browsers based on the runtime browser property.

```java
public class DriverFactory {

    public static WebDriver getDriver() {

        String browser = System.getProperty("browser", "chrome");

        switch (browser.toLowerCase()) {

            case "chrome":
                return new ChromeDriver();

            case "firefox":
                return new FirefoxDriver();

            default:
                throw new IllegalArgumentException(
                    "Unsupported browser: " + browser);
        }
    }
}
```

**Purpose:**

- Reads the browser property.
- Creates the appropriate WebDriver instance.
- Returns the initialized WebDriver.

## 10. TestNG Browser Lifecycle

The TestNG `@BeforeMethod` lifecycle method calls `DriverFactory.getDriver()` to initialize the browser.

The `@AfterMethod` lifecycle method calls `driver.quit()` to close the browser and terminate the WebDriver session.

```java
@BeforeMethod
public void setUp() {
    driver = DriverFactory.getDriver();
}

@Test
public void loginTest() {
    driver.get("https://www.google.com");
}

@AfterMethod
public void tearDown() {
    if (driver != null) {
        driver.quit();
    }
}
```

**Execution flow:**

1. Maven passes the browser property.
2. TestNG starts executing the test.
3. `@BeforeMethod` initializes the browser.
4. `DriverFactory` creates the browser driver.
5. `@Test` executes the test.
6. `@AfterMethod` closes the browser using `driver.quit()`.

## 11. Difference Between Includes and Excludes

| Includes | Excludes |
|---|---|
| Selects matching test classes | Skips matching test classes |
| Executes specified classes | Prevents specified classes from execution |
| Uses `<includes>` | Uses `<excludes>` |

## 12. Important Maven Commands

| Command | Purpose |
|---|---|
| `mvn clean` | Removes previous build output |
| `mvn test` | Executes tests |
| `mvn clean test` | Cleans and executes tests |
| `mvn clean test -Dbrowser=chrome` | Executes tests with Chrome property |
| `mvn clean test -Dbrowser=firefox` | Executes tests with Firefox property |

## 13. Key Learnings

- Configuring Maven Surefire Plugin.
- Understanding TestNG execution without `testng.xml`.
- Understanding Surefire naming conventions.
- Including specific test classes.
- Excluding specific test classes.
- Passing system properties through Maven commands.
- Reading runtime properties in Java.
- Creating a Selenium DriverFactory.
- Understanding TestNG browser initialization and teardown lifecycle.

## 14. Execution Reports

Maven Surefire generates test execution reports under:

`target/surefire-reports/`

These reports contain test execution details, including passed, failed and skipped tests.
