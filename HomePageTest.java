package com.fitness.tests;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    @Test
    public void verifyHomePageTitle() {

        String title = driver.getTitle();

        Assert.assertTrue(
            title.toLowerCase().contains("fitness"),
            "Home page title is incorrect"
        );
    }

    @Test
    public void verifyMainHeading() {

        boolean heading = driver.findElements(
            By.xpath("//*[contains(normalize-space(.),'Free Gym Management App')]")
        ).size() > 0;

        Assert.assertTrue(heading, "Main heading not found");
    }


@Test
public void verifyRegisterButton() {

    boolean button = driver.findElements(
        By.xpath(
            "//*[self::button or self::a]" +
            "[contains(normalize-space(.),'Register my gym free')]"
        )
    ).stream().anyMatch(element -> element.isDisplayed());

    Assert.assertTrue(
        button,
        "Register my gym free button not found"
    );
}

}

