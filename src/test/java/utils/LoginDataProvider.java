package utils;

import org.testng.annotations.DataProvider;

public class LoginDataProvider {
    @DataProvider(name="loginData")
    public static Object[][] getLoginData(){
        return new Object[][]{
                {"test@mail.ru", "qwerty123", "success", "Мои полисы"},
                {"testmail.ru","qwerty123","fail","Авторизация"},
                {"test@mail,ru","123","fail","Авторизация"},
                {"","","fail","Авторизация"},
        };
    }
    @DataProvider(name = "validLoginData")
    public static Object[][] getValidLoginData(){
        return new Object[][]{
                {"test@mail.ru", "qwerty123", "success", "Мои полисы"},
        };
    }
}
