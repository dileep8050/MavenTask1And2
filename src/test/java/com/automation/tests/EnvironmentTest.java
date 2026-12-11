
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
