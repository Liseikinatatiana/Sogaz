package tests;

import enums.PageTitle;
import utils.LoginDataProvider;
import org.testng.annotations.Test;
import static org.testng.AssertJUnit.assertEquals;

public class AuthTest extends BaseTest {

    @Test(dataProvider = "loginData", dataProviderClass = LoginDataProvider.class)
    public void checkLoginScenarios(String email, String password, String expectedResult, String expectedTitle) {
        // 1. Открыть главную страницу
        sogazPage.open();

        // 2. Нажать кнопку "Войти"
        sogazPage.clickLoginButton();

        // 3. Ввести email и пароль, нажать "Вход"
        authPage.login(email, password);

        // 4. Проверка результата
        if (expectedResult.equals("success")) {
            policyPage.closeAppPopup();
            assertEquals(expectedTitle, policyPage.getTitle());
        } else {
            assertEquals(expectedTitle, authPage.getTitle());
        }
    }

    @Test(dataProvider = "validLoginData",dataProviderClass = LoginDataProvider.class)
    public void addPolicyClick(String email,String password,String expected,String title){
        sogazPage.open();
        sogazPage.clickLoginButton();
        authPage.login(email, password);
        authPage.clickLoginBtn();
        policyPage.closeAppPopup();
        policyPage.clickAddPolicyBtn();
        assertEquals(addPage.getTitle(), PageTitle.POLICY_SEARCH.getDisplayName());
    }
}