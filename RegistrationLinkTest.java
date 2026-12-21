
package com.fitness.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegistrationLinkTest extends BaseTest {

    @Test
    public void verifyHomeRegistrationButton() {

        boolean register = driver.findElements(
            By.xpath(
                "//*[self::button or self::a]" +
                "[contains(normalize-space(.),'Register my gym free')]"
            )
        ).stream().anyMatch(element -> element.isDisplayed());

        Assert.assertTrue(
            register,
            "Home registration button not found"
        );
    }

    @Test
    public void verifyLoginRegistrationLink() {

        driver.findElement(
            By.xpath("//a[normalize-space()='Log in']")
        ).click();

        boolean register = driver.findElements(
            By.xpath("//a[contains(normalize-space(.),'Register free')]")
        ).stream().anyMatch(element -> element.isDisplayed());

        Assert.assertTrue(
            register,
            "Register free link not found on login page"
        );
    }
}
