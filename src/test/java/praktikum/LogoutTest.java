package praktikum;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import praktikum.api.UserApiHelper;
import praktikum.pageobject.*;
import static org.junit.Assert.assertTrue;

public class LogoutTest extends BaseTest {

    private final String email = "logout_test_" + System.currentTimeMillis() + "@yandex.ru";
    private final String password = "123456";
    private final String name = "Тестовый";
    private String accessToken;

    @Before
    public void createUserAndLogin() throws Exception {
        accessToken = UserApiHelper.registerUser(email, password, name);

        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickLoginButton();
        new LoginPage(driver).login(email, password);
        mainPage.isOrderButtonDisplayed();
    }

    @Test
    @DisplayName("Выход из аккаунта")
    @Description("Проверяет, что пользователь может выйти из аккаунта через кнопку 'Выход' в личном кабинете")
    public void testLogout() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickProfileLink();

        ProfilePage profilePage = new ProfilePage(driver);
        profilePage.isProfilePageDisplayed();
        profilePage.clickLogout();

        LoginPage loginPage = new LoginPage(driver);
        assertTrue("После выхода должна отобразиться страница входа",
                loginPage.isLoginPageDisplayed());
    }

    @After
    public void deleteUser() throws Exception {
        if (accessToken != null) {
            UserApiHelper.deleteUser(accessToken);
        }
    }
}