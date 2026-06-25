package tests;

import io.qameta.allure.*;
import jdk.jfr.Description;
import org.testng.annotations.Test;
import utils.LoginDataProvider;

@Epic("СОГАЗ")
@Feature("Поиск полиса")
public class AddTest extends BaseTest{
    @Test(dataProvider = "validLoginData",dataProviderClass = LoginDataProvider.class)
    @Story("Проверка поиска полиса")
    @Severity(SeverityLevel.NORMAL)
    @Description("Проверяем, что после ввода номера полиса и нажатии 'Найти' отображается результат")
    public void testAddPolicy(String email,String password,String expected,String title){
    sogazPage.open();
    sogazPage.clickLoginButton();
    authPage.login(email, password);
    authPage.clickLoginBtn();
    policyPage.closeAppPopup();
    policyPage.clickAddPolicyBtn();
    addPage.enterPolicyNumber("123");
    addPage.clickFindBtn();
    addPage.waitForResult();
    }
}
