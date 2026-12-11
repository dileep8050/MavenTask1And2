# Selenium TestNG Maven Project

## Project Overview

This project demonstrates Maven project creation, dependency management, TestNG test execution, and Maven build lifecycles using Java.

## Technologies Used

- Java 21
- Apache Maven
- Selenium 4.33.0
- TestNG 7.11.0
- IntelliJ IDEA

---

# Task 1: Maven Project Creation and Test Execution

## 1. Create Maven Project Using Archetype

Executed the following command in the IntelliJ terminal:

```bash
mvn archetype:generate -DgroupId=com.automation -DartifactId=selenium-testng -DarchetypeArtifactId=maven-archetype-quickstart -DinteractiveMode=false
```

### Command Explanation

| Parameter | Purpose |
|---|---|
| `mvn` | Executes Maven |
| `archetype:generate` | Generates a Maven project using a template |
| `-DgroupId` | Defines the project group ID |
| `-DartifactId` | Defines the project name |
| `-DarchetypeArtifactId` | Selects the Maven project template |
| `-DinteractiveMode=false` | Runs without interactive prompts |

### Generated Project Structure

```text
selenium-testng
├── src
│   ├── main
│   │   └── java
│   │       └── com
│   │           └── automation
│   │               └── App.java
│   └── test
│       └── java
│           └── com
│               └── automation
├── pom.xml
```

## 2. Add Dependencies in pom.xml

Added Selenium and TestNG dependencies.

```xml
<dependencies>

    <!-- Selenium Dependency -->
    <dependency>
        <groupId>org.seleniumhq.selenium</groupId>
        <artifactId>selenium-java</artifactId>
        <version>4.33.0</version>
        <scope>compile</scope>
    </dependency>

    <!-- TestNG Dependency -->
    <dependency>
        <groupId>org.testng</groupId>
        <artifactId>testng</artifactId>
        <version>7.11.0</version>
        <scope>test</scope>
    </dependency>

</dependencies>
```

### Dependency Scopes

| Scope | Purpose |
|---|---|
| `compile` | Available during compilation and runtime |
| `test` | Available only during test compilation and execution |

## 3. Java Compiler Configuration

Configured Java 21 in `pom.xml`.

```xml
<properties>
    <maven.compiler.release>21</maven.compiler.release>
    <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
</properties>
```

## 4. Create TestNG Test Class

Created `LoginTest.java` inside `src/test/java/com/automation`.

```java
package com.automation;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest {

    @Test
    public void loginTest() {
        System.out.println("Login test executed");
        Assert.assertTrue(true);
    }

    @Test
    public void signupTest() {
        System.out.println("Signup test executed");
        Assert.assertEquals("Selenium", "Selenium");
    }
}
```

## 5. Execute Maven Commands

| Command | Purpose |
|---|---|
| `mvn compile` | Compiles main Java source code |
| `mvn test-compile` | Compiles main and test Java code |
| `mvn test` | Executes TestNG test cases |
| `mvn clean test` | Deletes old build files and executes tests |
| `mvn package` | Packages the project into a JAR file |

### Test Execution Result

```text
Tests run: 2
Failures: 0
Errors: 0
Skipped: 0

BUILD SUCCESS
```

### Generated Output

- JAR file: `target/selenium-testng-1.0-SNAPSHOT.jar`
- Test reports: `target/surefire-reports/`

---

# Task 2: Maven Build Lifecycles and Build Phases

## 1. Maven Build Lifecycles

Maven has three main build lifecycles.

| Lifecycle | Purpose |
|---|---|
| Clean | Removes previously generated build files |
| Default | Compiles code, executes tests and packages the project |
| Site | Generates project documentation |

## 2. Default Lifecycle Phases

| Phase | Purpose | Command |
|---|---|---|
| validate | Validates the project | `mvn validate` |
| compile | Compiles main Java code | `mvn compile` |
| test-compile | Compiles main and test Java code | `mvn test-compile` |
| test | Executes test cases | `mvn test` |
| package | Creates JAR/WAR file | `mvn package` |
| verify | Performs additional checks | `mvn verify` |
| install | Installs the package in the local Maven repository | `mvn install` |
| deploy | Publishes the package to a remote Maven repository | `mvn deploy` |

### Important Concept

When we execute a particular phase, Maven executes all preceding phases in that lifecycle.

For example:

```bash
mvn package
```

Maven executes the required earlier phases, including validation, compilation and testing, before packaging the application.

## 3. Clean Lifecycle Phases

| Phase | Purpose |
|---|---|
| pre-clean | Executes tasks before cleaning |
| clean | Deletes the target directory |
| post-clean | Executes tasks after cleaning |

### Command Executed

```bash
mvn clean
```

**Result:** The existing `target` directory and its generated files were deleted.

## 4. Site Lifecycle Phases

| Phase | Purpose |
|---|---|
| pre-site | Executes tasks before documentation generation |
| site | Generates project documentation |
| post-site | Executes tasks after documentation generation |
| site-deploy | Publishes generated documentation to a configured site |

### Command Executed

```bash
mvn site
```

**Result:** Maven generated project documentation under:

```text
target/site/
```

## 5. Difference Between Package, Install and Deploy

| Command | Purpose |
|---|---|
| `mvn package` | Creates the JAR inside the target directory |
| `mvn install` | Installs the JAR in the local Maven repository |
| `mvn deploy` | Publishes the JAR to a remote Maven repository |

## 6. Combined Maven Command

### Command Executed

```bash
mvn clean package
```

### Execution Flow

1. `clean` – Deletes the existing target directory.
2. `validate` – Validates the project.
3. `compile` – Compiles main Java code.
4. `test-compile` – Compiles test Java code.
5. `test` – Executes TestNG test cases.
6. `package` – Creates the JAR file.

**Result:** Test cases executed and the JAR file was generated successfully.

---

# Final Conclusion

Successfully completed both tasks:

1. Created a Maven project using Maven Archetype.
2. Added Selenium and TestNG dependencies.
3. Created and executed TestNG test cases using Maven commands.
4. Explored the three Maven build lifecycles.
5. Understood important Maven build phases.
6. Executed Maven commands and verified their outputs.

**Build Status:** BUILD SUCCESS