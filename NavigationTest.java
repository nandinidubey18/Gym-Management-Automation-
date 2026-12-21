
package com.fitness.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class NavigationTest extends BaseTest {

    @Test
    public void verifyFeaturesLink() {

        Assert.assertTrue(
            driver.findElements(By.linkText("Features")).size() > 0
        );
    }

    @Test
    public void verifyHowItWorksLink() {

        Assert.assertTrue(
            driver.findElements(By.linkText("How it works")).size() > 0
        );
    }

    @Test
    public void verifyPricingLink() {

        Assert.assertTrue(
            driver.findElements(By.linkText("Pricing")).size() > 0
        );
    }

    @Test
    public void verifyFAQLink() {

        Assert.assertTrue(
            driver.findElements(By.linkText("FAQ")).size() > 0
        );
    }

    @Test
    public void verifyBlogLink() {

        Assert.assertTrue(
            driver.findElements(By.linkText("Blog")).size() > 0
        );
    }

    @Test
    public void verifySupportLink() {

        Assert.assertTrue(
            driver.findElements(By.linkText("Support")).size() > 0
        );
    }
}

