package tests;

import io.qameta.allure.Step;
import io.qameta.allure.testng.AllureTestNg;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import pages.*;
import utils.TestListener;

import java.time.Duration;

@Listeners({AllureTestNg.class, TestListener.class})
public class BaseTest {
    public WebDriver driver;
    SogazPage sogazPage;
    AuthPage authPage;
    PolicyPage policyPage;
    AddPage addPage;
    TravelPage travelPage;
    AbroadPage abroadPage;

    @Step("Открытие браузера")
    @BeforeMethod
    public void setup() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        org.testng.Reporter.getCurrentTestResult().getTestContext().setAttribute("driver",driver);
        sogazPage = new SogazPage(driver);
        authPage = new AuthPage(driver);
        policyPage = new PolicyPage(driver);
        addPage = new AddPage(driver);
        travelPage = new TravelPage(driver);
        abroadPage = new AbroadPage(driver);
    }

    @Step("Закрытие браузера")
    @AfterMethod
    public void close() {
        driver.quit();
    }
}
