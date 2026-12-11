# Task 02 – Question 2: Handling Maven Profiles

## 1. Objective

Configure Maven profiles to support multiple environments such as QA, UAT and PROD.

The browser type and application base URL are selected based on the active Maven profile.

## 2. Maven Profiles Configuration

Configured three Maven profiles inside `pom.xml`.

### QA Profile

```xml
<profile>
    <id>qa</id>

    <activation>
        <activeByDefault>true</activeByDefault>
    </activation>

    <properties>
        <browser>chrome</browser>
        <baseUrl>https://qa.example.com</baseUrl>
    </properties>
</profile>
```

### UAT Profile

```xml
<profile>
    <id>uat</id>

    <properties>
        <browser>firefox</browser>
        <baseUrl>https://uat.example.com</baseUrl>
    </properties>
</profile>
```

### PROD Profile

```xml
<profile>
    <id>prod</id>

    <properties>
        <browser>chrome</browser>
        <baseUrl>https://prod.example.com</baseUrl>
    </properties>
</profile>
```

## 3. Surefire System Property Configuration

Configured Maven Surefire to pass the active profile properties to Java as system properties.

```xml
<configuration>
    <systemPropertyVariables>
        <browser>${browser}</browser>
        <baseUrl>${baseUrl}</baseUrl>
    </systemPropertyVariables>
</configuration>
```

**Purpose:**

- `${browser}` passes the browser value.
- `${baseUrl}` passes the application URL.
- Java can access these values using `System.getProperty()`.

## 4. EnvironmentTest.java

Created `EnvironmentTest.java` under:

`src/test/java/com/automation/tests`

```java
package com.automation.tests;

import org.testng.annotations.Test;

public class EnvironmentTest {

    @Test
    public void verifyEnvironment() {

        String browser = System.getProperty("browser");
        String baseUrl = System.getProperty("baseUrl");

        System.out.println("Selected Browser: " + browser);
        System.out.println("Selected Environment URL: " + baseUrl);
    }
}
```

**Purpose:**

Reads the browser and base URL from Java system properties and displays the selected environment configuration.

## 5. Execute Tests by Enabling Profiles

Maven supports profile activation using the `-P` option.

### Execute QA

```bash
mvn clean test -Pqa
```

Expected configuration:

- Browser: Chrome
- Base URL: https://qa.example.com

### Execute UAT

```bash
mvn clean test -Puat
```

Expected configuration:

- Browser: Firefox
- Base URL: https://uat.example.com

### Execute PROD

```bash
mvn clean test -Pprod
```

Expected configuration:

- Browser: Chrome
- Base URL: https://prod.example.com

## 6. Default Active Profile

Configured QA as the default active profile using:

```xml
<activation>
    <activeByDefault>true</activeByDefault>
</activation>
```

When no profile is explicitly specified, Maven automatically activates QA.

### Command

```bash
mvn clean test
```

Expected configuration:

- Active Profile: QA
- Browser: Chrome
- Base URL: https://qa.example.com

## 7. Verify Active Profiles

Used Maven Help Plugin to identify active profiles.

### Verify QA

```bash
mvn help:active-profiles -Pqa
```

### Verify UAT

```bash
mvn help:active-profiles -Puat
```

### Verify PROD

```bash
mvn help:active-profiles -Pprod
```

## 8. Important Maven Commands

| Command | Purpose |
|---|---|
| `mvn clean test -Pqa` | Execute tests using QA |
| `mvn clean test -Puat` | Execute tests using UAT |
| `mvn clean test -Pprod` | Execute tests using PROD |
| `mvn clean test` | Execute tests using default QA profile |
| `mvn help:active-profiles -Pqa` | Verify QA profile activation |
| `mvn help:active-profiles -Puat` | Verify UAT profile activation |
| `mvn help:active-profiles -Pprod` | Verify PROD profile activation |

## 9. Execution Flow

1. Pass the Maven profile using `-P`.
2. Maven activates the selected profile.
3. Maven loads the corresponding browser and base URL properties.
4. Surefire passes these values to Java as system properties.
5. TestNG executes `EnvironmentTest`.
6. Java reads the properties using `System.getProperty()`.
7. The selected browser and environment URL are displayed.

## 10. Key Learnings

- Understanding Maven profiles.
- Configuring multiple environment profiles.
- Activating profiles using `-P`.
- Configuring a default active profile.
- Passing Maven properties to Surefire.
- Reading system properties in Java.
- Managing environment-specific browser and base URL configurations.

## 11. Execution Reports

Maven Surefire generates test execution reports under:

`target/surefire-reports/`
