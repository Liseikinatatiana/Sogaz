package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AbroadPage extends BasePage {

    private final By title = By.xpath("//*[text()='за рубеж']");
    private static final String COUNTRY_PATTERN = "//button[text()='%s']";
    private final By ageInput = By.cssSelector("[placeholder='Полных лет']");
    private final By checkOutBtn = By.xpath("//*[text()='Рассчитать']");
    private final By continueBtn = By.xpath("//*[text()='Продолжить']");

    public AbroadPage(WebDriver driver) {
        super(driver);
    }
    @Step("Получить заголовок страницы 'За рубеж'")
    public String getTitle() {
        return driver.findElement(title).getText();
    }

    @Step("Выбрать страну {countryName}")
    public void clickCountry(String countryName) {
        String xpath = String.format(COUNTRY_PATTERN, countryName);
        driver.findElement(By.xpath(xpath)).click();
    }

    @Step("Ввести возраст {age}")
    public void enterAge(String age) {
        driver.findElement(ageInput).sendKeys(age);
    }

    @Step("Нажать кнопку 'Рассчитать'")
    public void clickCheckOutBtn() {
        driver.findElement(checkOutBtn).click();
    }

    @Step("Проверить, отображается ли кнопка 'Продолжить'")
    public boolean isContinueBtnDisplayed() {
        try {
            return driver.findElement(continueBtn).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
