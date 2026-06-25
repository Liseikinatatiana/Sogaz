package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class PolicyPage extends BasePage {

    //Локаторы
    private final By title = By.xpath("//*[text()='Мои полисы']");
    private final By addPolicyBtn = By.xpath("//*[text()='Добавить полис']");
    private final By closeAppPopup = By.xpath("//button[@data-fancybox-close]//*[local-name()='path' and contains(@d, 'M12 10.6')]");

    public PolicyPage(WebDriver driver) {
        super(driver);
    }

    @Step("Получить заголовок страницы 'Мои полисы'")
    public String getTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(title)).getText();
    }

    @Step("Закрыть поп-ап приложение(если есть)")
    public void closeAppPopup() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(closeAppPopup)).click();
        } catch (TimeoutException e) {
        }
    }

    @Step("Нажать кнопку 'Добавить полис'")
    public void clickAddPolicyBtn() {
        try {
            //Пробуем обычный клик
            wait.until(ExpectedConditions.elementToBeClickable(addPolicyBtn)).click();
        } catch (ElementClickInterceptedException e) {
            //Если перекрыто - клик через JavaScript
            WebElement button = driver.findElement(addPolicyBtn);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
        }
    }
}
