package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AddPage extends BasePage {

    private final By title = By.xpath("//*[text()='Поиск полиса']");
    private final By findBtn = By.xpath("//button[@class='btn']");
    private final By policyNumber = By.id("POLICY_NUMBER");

    public AddPage(WebDriver driver) {
        super(driver);
    }

    @Step("Получить заголовок страницы 'Поиск полиса'")
    public String getTitle() {
        return driver.findElement(title).getText();
    }

    @Step("Ввести номер полиса: {number}")
    public void enterPolicyNumber(String number) {
        driver.findElement(policyNumber).sendKeys(number);
    }

    @Step("Нажать кнопку 'Найти'")
    public void clickFindBtn() {
        driver.findElement(findBtn).click();
    }

    @Step("Ожидать появления результата поиска")
    public void waitForResult() {
        try {
            // Ждём появления ЛЮБОГО элемента, который может появиться после поиска
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(), 'Найден')]")),
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(), 'не найден')]")),
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='error']")),
                    ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".result, .message, .alert"))
            ));
        } catch (TimeoutException e) {
            // Если за 10 секунд ничего не появилось — падаем с сообщением о баге
            throw new AssertionError("БАГ: После нажатия 'Найти' страница зависла. Результат не отображается.");
        }
    }
}
