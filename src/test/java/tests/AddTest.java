package tests;

import org.testng.annotations.Test;
import utils.LoginDataProvider;

public class AddTest extends BaseTest{
    @Test(dataProvider = "validLoginData",dataProviderClass = LoginDataProvider.class)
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

