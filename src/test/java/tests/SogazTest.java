package tests;

import enums.PageTitle;
import io.qameta.allure.*;
import jdk.jfr.Description;
import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertEquals;

@Epic("СОГАЗ")
@Feature("Главная страница")
public class SogazTest extends BaseTest {
    @Test
    @Story("Авторизация")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Проверяем, что при нажатии на 'Войти' открывается страница авторизации")
    public void CheckLogin() {
        sogazPage.open();
        sogazPage.clickLoginButton();
        assertEquals(authPage.getTitle(),PageTitle.LOGIN.getDisplayName());
    }

    @Test
    @Story("Путешествия")
    @Severity(SeverityLevel.NORMAL)
    @Description("Проверяем, что при нажатии на 'Путешествия' открывается страница с соответствующим заголовком")
    public void CheckTravel(){
        sogazPage.open();
        sogazPage.clickTravelBtn();
        assertEquals(travelPage.getTitle(), PageTitle.TRAVEL.getDisplayName());
    }
}
