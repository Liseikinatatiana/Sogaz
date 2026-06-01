package pages;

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
    private final By passwordInput =By.cssSelector("[id=form_auth-pass]");
    private final By closeButton = By.xpath("//*[text()='Закрыть']"); //временное всплывающее окно


    public AuthPage(WebDriver driver) {
        super(driver);
    }

    //Проверка заголовка страницы
    public String getTitle(){
        return driver.findElement(title).getText();
    }

    public boolean pageTitleDisplayed(){
        return driver.findElement(title).isDisplayed();
    }

    //Метод для ввода email
    public void enterEmail(String email){
        driver.findElement(loginInput).sendKeys(email);
    }

    //Метод для ввода password
    public void enterPassword(String password){
        driver.findElement(passwordInput).sendKeys(password);
    }

    //Метод для нажатия по кнопке "Вход"

    public void clickLoginBtn(){
        List<WebElement> buttons = driver.findElements(By.xpath("//button[@name='Login' and @value='Вход']"));
        for (WebElement button : buttons) {
            if (button.isDisplayed() && button.isEnabled()) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
                break;
            }
        }
    }

    //Комбинированный метод для логина
    public void login(String email,String password){
        enterEmail(email);
        enterPassword(password);
        clickLoginBtn();
    }

    //Метод для нажатия по кнопке "Закрыть"(всплывающие окна)
    public  void clickCloseButton(){
        try {
            driver.findElement(closeButton).click();
        } catch (Exception e) {

        }

        }

    }
