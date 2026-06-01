package utils;

import org.testng.annotations.DataProvider;

public class LoginDataProvider {
    @DataProvider(name="loginData")
    public static Object[][] getLoginData(){
        return new Object[][]{
                {"test@mail.ru", "test123", "success", "Мои полисы"},
                {"testmail.ru","123","fail","Авторизация"},
                {"testmail,ru","test123","fail","Авторизация"},
                {"","","fail","Авторизация"}
        };
    }
}
