package tests;

import org.testng.annotations.Test;

import static org.testng.AssertJUnit.assertEquals;

public class SogazTest extends BaseTest {
    @Test
    public void CheckLogin() {
        sogazPage.open();
        sogazPage.clickLoginButton();
        assertEquals(authPage.getTitle(), "Авторизация");
    }
}
