
package com.fitness.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginPageTest extends BaseTest {

    @Test
    public void verifyLoginPage() {

        driver.findElement(
            By.xpath("//a[normalize-space()='Log in']")
        ).click();

        Assert.assertTrue(
            driver.getPageSource().contains("Mobile number"),
            "Login page not displayed"
        );
    }

    @Test
    public void verifyMobileNumberField() {

        driver.findElement(
            By.xpath("//a[normalize-space()='Log in']")
        ).click();

        WebElement mobile = driver.findElement(
            By.cssSelector("input[type='tel']")
        );

        Assert.assertTrue(mobile.isDisplayed());
    }


@Test
public void verifySendCodeButton() {

    driver.findElement(
        By.xpath("//a[normalize-space()='Log in']")
    ).click();

    boolean button = driver.findElements(
        By.xpath("//button[normalize-space()='Send OTP Now']")
    ).size() > 0;

    Assert.assertTrue(
        button,
        "Send OTP Now button not found"
    );
}

@Test
public void verifyInvalidLoginMessage() {

    driver.findElement(
        By.xpath("//a[normalize-space()='Log in']")
    ).click();

    boolean errorMessage = driver.findElements(
        By.xpath("//*[contains(text(),'Invalid Password')]")
    ).stream().anyMatch(element -> element.isDisplayed());

    Assert.assertTrue(
        errorMessage,
        "Invalid Password message not found"
    );
}

    @Test
    public void verifyRegisterFreeLink() {

        driver.findElement(
            By.xpath("//a[normalize-space()='Log in']")
        ).click();

        boolean registerLink = driver.findElements(
            By.xpath("//a[contains(normalize-space(.),'Register free')]")
        ).size() > 0;

        Assert.assertTrue(registerLink);
    }
}
