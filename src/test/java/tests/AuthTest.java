package tests;

import enums.PageTitle;
import io.qameta.allure.*;
import utils.LoginDataProvider;
import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertEquals;

@Epic("СОГАЗ")
@Feature("Авторизация")
public class AuthTest extends BaseTest {

    @Test(dataProvider = "loginData", dataProviderClass = LoginDataProvider.class)
    @Story("Негативные и позитивные сценарии логина")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Проверяем сценарии логина: успешный вход и ошибки")
    public void checkLoginScenarios(String email, String password, String expectedResult, String expectedTitle) {
        sogazPage.open();
        sogazPage.clickLoginButton();
        authPage.login(email, password);
        if (expectedResult.equals("success")) {
            policyPage.closeAppPopup();
            assertEquals(expectedTitle, policyPage.getTitle());
        } else {
            assertEquals(expectedTitle, authPage.getTitle());
        }
    }

    @Test(dataProvider = "validLoginData", dataProviderClass = LoginDataProvider.class)
    @Story("Добавление полиса")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Проверяем,что авторизованный пользователь может перейти на страницу поиска полиса")
    public void addPolicyClick(String email, String password, String expected, String title) {
        sogazPage.open();
        sogazPage.clickLoginButton();
        authPage.login(email, password);
        authPage.clickLoginBtn();
        policyPage.closeAppPopup();
        policyPage.clickAddPolicyBtn();
        assertEquals(addPage.getTitle(), PageTitle.POLICY_SEARCH.getDisplayName());
    }
}
