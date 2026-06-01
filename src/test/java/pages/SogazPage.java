package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SogazPage extends BasePage {
    // Локаторы
    private final By loginButton = By.xpath("//*[text()='Войти']");
    private final By closeButton = By.xpath("//*[text()='Закрыть']");//временное всплывающее окно
    private final By appPopup = By.xpath("//*[text()='Установить приложение']");

    public SogazPage(WebDriver driver) {
        super(driver);
    }

    //Метод лоя открытия страницы
    public void open() {
        driver.get(BasePage.BASE_URL);
    }

    //Метод для нажатия по кнопке "Войти"
    public void clickLoginButton() {
        clickCloseButton();
        driver.findElement(loginButton).click();
    }

    //Метод для нажатия по кнопке "Закрыть"(всплывающие окна)
    public void clickCloseButton() {
        try {
            driver.findElement(closeButton).click();
        } catch (Exception e) {
        }
    }
}
