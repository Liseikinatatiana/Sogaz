package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class PolicyPage extends BasePage {

    //Локаторы
    private final By title = By.xpath("//*[text()='Мои полисы']");
    private final By technicalWorksPopup = By.xpath("//*[contains(text(),'плановые работы')]");
    private final By closeTechnicalPopup = By.xpath("//button[contains(text(),'Закрыть')]");
    private final By appPopup = By.xpath("//*[text()='Установить приложение']");
    private final By closeAppPopup = By.xpath("//button[@data-fancybox-close]//*[local-name()='path' and contains(@d, 'M12 10.6')]");


    public PolicyPage(WebDriver driver) {
        super(driver);
    }

    //Проверка заголовка страницы
    public String getTitle() {
       return wait.until(ExpectedConditions.visibilityOfElementLocated(title)).getText();
    }

    public void closeTechnicalWorksPopup(){
        try {
            wait.until(ExpectedConditions.elementToBeClickable(closeTechnicalPopup)).click();
        } catch (Exception e) {
        }
    }

    public void closeAppPopup(){
        try{
            wait.until(ExpectedConditions.elementToBeClickable(closeAppPopup)).click();
        } catch (TimeoutException e) {
        }
    }

    public boolean isPopupDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(appPopup));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}
