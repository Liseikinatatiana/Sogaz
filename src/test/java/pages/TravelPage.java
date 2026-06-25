package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TravelPage extends BasePage {

    private final By title = By.xpath("//*[text()='Путешествие']");
    private final By abroadBtn = By.xpath("//*[contains(text(),'за границу')]");

    @Step("Получить заголовок страницы 'Путешествия'")
    public String getTitle() {
        return driver.findElement(title).getText();
    }

    public TravelPage(WebDriver driver) {
        super(driver);
    }

    @Step("Нажать кнопку 'За границу'")
    public void clickAbroadBtn() {
        driver.findElement(abroadBtn).click();
    }
}
