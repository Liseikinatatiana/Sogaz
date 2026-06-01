package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.AuthPage;
import pages.PolicyPage;
import pages.SogazPage;

import java.time.Duration;

public class BaseTest {
    public WebDriver driver;
    SogazPage sogazPage;
    AuthPage authPage;
    PolicyPage policyPage;

    @BeforeMethod
    public void setup() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        sogazPage = new SogazPage(driver);
        authPage = new AuthPage(driver);
        policyPage = new PolicyPage(driver);
    }

    //*@AfterMethod
    public void close() {
        driver.quit();
    }
}
