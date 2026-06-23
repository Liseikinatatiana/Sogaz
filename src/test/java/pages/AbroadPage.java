package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AbroadPage extends BasePage {

    private final By title = By.xpath("//*[text()='за рубеж']");
    private final By turkeyBtn = By.xpath("//button[text()='ТУРЦИЯ']");
    private final By chinaBtn = By.xpath("//button[text()='КИТАЙ']");
    private final By thailandBtn = By.xpath("//button[text()='ТАИЛАНД']");
    private final By ageInput = By.cssSelector("[placeholder='Полных лет']");
    private final By checkOutBtn = By.xpath("//*[text()='Рассчитать']");
    private final By continueBtn = By.xpath("//*[text()='Продолжить']");

    public AbroadPage(WebDriver driver) {
        super(driver);
    }

    public String getTitle() {
        return driver.findElement(title).getText();
    }

    public void clickTurkeyBtn() {
        driver.findElement(turkeyBtn).click();
    }

    public void enterAge(String age) {
        driver.findElement(ageInput).sendKeys(age);
    }

    public void clickCheckOutBtn() {
        driver.findElement(checkOutBtn).click();
    }

    public void clickContinueBtn() {
        driver.findElement(continueBtn).click();
    }

    public boolean isContinueBtnDisplayed() {
        try {
            return driver.findElement(continueBtn).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
