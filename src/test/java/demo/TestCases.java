package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;

// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;
import net.bytebuddy.asm.Advice.Enter;

class Mug {
    String title;
    String imageUrl;
    int reviews;

    public Mug(String title, String imageUrl, int reviews) {
        this.title = title;
        this.imageUrl = imageUrl;
        this.reviews = reviews;
    }
}

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation.
     * Follow `testCase01` `testCase02`... format or what is provided in
     * instructions
     */

    @Test
    public void testCase01() throws InterruptedException {
        System.out.println("Started testCase01");
        Wrappers.navigateToUrl(driver, "http://www.flipkart.com/");
        Thread.sleep(5000);
        By closeButton = By.xpath("//span[@role='button']");
        Wrappers.waitForElement(driver, closeButton).click();
        Thread.sleep(5000);
        By searchBox = By.xpath("(//input[@name='q'])[1]");
        WebElement searchElement = driver.findElement(searchBox);
        Wrappers.enterTextAndEnter(searchElement, "Washing Machine");
        Thread.sleep(5000);
        By popularityButton = By.xpath("//div[text()='Popularity']");
        driver.findElement(popularityButton).click();
        Thread.sleep(5000);
        By ratings = By.xpath("//div[@class='MKiFS6']");
        int count = Wrappers.countRatingsLessThanOrEqualToFour(driver, ratings);
        System.out.println("Items with rating <= 4 stars = " + count);
        System.out.println("End testCase01");
    }

    @Test
    public void testCase02() throws InterruptedException {
        System.out.println("Started testCase02");
        driver.get("http://www.flipkart.com/");
        Thread.sleep(5000);
        WebElement searchBox = driver.findElement(By.xpath("(//input[@name='q'])[1]"));
        searchBox.click();
        searchBox.sendKeys("iPhone");
        searchBox.sendKeys(Keys.ENTER);
        Thread.sleep(5000);
        List<WebElement> discounts = driver.findElements(By.xpath("//span[contains(text(),'% off')]"));
        System.out.println("Discounts found = " + discounts.size());
        for (WebElement discount : discounts) {
            System.out.println(discount.getText());
        }
        System.out.println("End testCase02");
    }

    @Test
    public void testCase03() throws InterruptedException {
        System.out.println("Started testCase03");
        driver.get("http://www.flipkart.com/");
        Thread.sleep(5000);
        WebElement searchBox = driver.findElement(By.xpath("(//input[@name='q'])[1]"));
        searchBox.click();
        searchBox.sendKeys("Coffee Mug");
        searchBox.sendKeys(Keys.ENTER);
        Thread.sleep(5000);
        WebElement filterButton = driver
                .findElement(By.xpath("//div[contains(text(),'4') and contains(text(),'above')]"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", filterButton);
        Thread.sleep(2000);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", filterButton);
        Thread.sleep(5000);
        List<WebElement> reviewCounts = driver.findElements(By.xpath("//span[contains(@class,'PvbNMB')]"));
        System.out.println("Review counts found = " + reviewCounts.size());
        List<WebElement> titles = driver.findElements(By.xpath("//a[contains(@class,'pIpigb')]"));
        System.out.println("Titles found = " + titles.size());
        List<WebElement> images = driver.findElements(By.xpath("//img[contains(@class,'UCc1lI')]"));
        System.out.println("Images found = " + images.size());
        List<Mug> mugs = new ArrayList<>();
        for (int i = 0; i < reviewCounts.size(); i++) {
            String reviewText = reviewCounts.get(i).getText();
            reviewText = reviewText.replace("(", "").replace(")", "").replace(",", "");
            int reviews = Integer.parseInt(reviewText);
            String title = titles.get(i).getText();
            String imageUrl = images.get(i).getAttribute("src");
            mugs.add(new Mug(title, imageUrl, reviews));
        }
        System.out.println("Total mugs = " + mugs.size());
        mugs.sort((a, b) -> b.reviews - a.reviews);
        System.out.println("Top 5 Coffee Mugs:");
        for (int i = 0; i < 5; i++) {
            System.out.println("Product " + (i + 1));
            System.out.println("Title: " + mugs.get(i).title);
            System.out.println("Image URL: " + mugs.get(i).imageUrl);
            System.out.println("Reviews: " + mugs.get(i).reviews);
        }
        System.out.println("End testCase03");
    }

    /*
     * Do not change the provided methods unless necessary, they will help in
     * automation and assessment
     */
    @BeforeTest
    public void startBrowser() {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest() {
        driver.close();
        driver.quit();

    }
}