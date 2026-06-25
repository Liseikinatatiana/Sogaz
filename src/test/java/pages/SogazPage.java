package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SogazPage extends BasePage {
    // Локаторы
    private final By loginButton = By.xpath("//*[text()='Войти']");
    private final By closeButton = By.xpath("//*[text()='Закрыть']");//временное всплывающее окно
    private final By travelBtn = By.xpath("//*[text()='Путешествия']");

    public SogazPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть главную страницу СОГАЗа")
    public void open() {
        driver.get(BasePage.BASE_URL);
    }

    @Step("Нажать кнопку 'Войти'")
    public void clickLoginButton() {
        clickCloseButton();
        driver.findElement(loginButton).click();
    }
    @Step("Нажать кнопку 'Путешествия'")
    public void clickTravelBtn() {
        driver.findElement(travelBtn).click();
    }

    @Step("Закрыть всплывающее окно (если есть)")
    public void clickCloseButton() {
        try {
            driver.findElement(closeButton).click();
        } catch (Exception e) {
        }
    }
}
