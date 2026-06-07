package demo.wrappers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */
    public static void navigateToUrl(WebDriver driver, String url) {
        System.out.println("Navigate -> " + url);
        driver.get(url);
    }

    public static void enterTextAndEnter(WebElement element, String text) {
        System.out.println("TypeElement -> " + text);
        element.sendKeys(text);
        element.sendKeys(Keys.ENTER);
    }

    public static WebElement waitForElement(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static int countRatingsLessThanOrEqualToFour(WebDriver driver, By locator) {
        List<WebElement> ratingElements = driver.findElements(locator);
        int count = 0;
        for (WebElement rating : ratingElements) {
            double ratingValue = Double.parseDouble(rating.getText());
            if (ratingValue <= 4.0) {
                count++;
            }
        }
        return count;
    }
}

//happy coding
