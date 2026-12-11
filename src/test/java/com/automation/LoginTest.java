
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
