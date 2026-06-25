package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class AuthPage extends BasePage {

    //Локаторы
    private final By title = By.cssSelector("[id=auth-title]");
    private final By loginInput = By.cssSelector("[id=form_auth-login]");
    private final By passwordInput = By.cssSelector("[id=form_auth-pass]");

    public AuthPage(WebDriver driver) {
        super(driver);
    }

    @Step("Проверить заголовок страницы авторизации")
    public String getTitle() {
        return driver.findElement(title).getText();
    }

    @Step("Ввести email:{email}")
    public void enterEmail(String email) {
        driver.findElement(loginInput).sendKeys(email);
    }

    @Step("Ввести пароль")
    public void enterPassword(String password) {
        driver.findElement(passwordInput).sendKeys(password);
    }

    @Step("Нажать кнопку 'Вход'")
    public void clickLoginBtn() {
        List<WebElement> buttons = driver.findElements(By.xpath("//button[@name='Login' and @value='Вход']"));
        for (WebElement button : buttons) {
            if (button.isDisplayed() && button.isEnabled()) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
                break;
            }
        }
    }

    @Step("Выполнить вход: email={email}, password=****")
    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLoginBtn();
    }
}
