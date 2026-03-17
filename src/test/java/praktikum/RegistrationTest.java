package praktikum;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import praktikum.pageobject.LoginPage;
import praktikum.pageobject.RegisterPage;
import static org.junit.Assert.assertTrue;

public class RegistrationTest extends BaseTest {

    @Test
    @DisplayName("Успешная регистрация")
    @Description("Проверяет, что пользователь может зарегистрироваться с валидными данными и попадает на страницу входа")
    public void testSuccessfulRegistration() throws Exception {
        String email = "test_" + System.currentTimeMillis() + "@yandex.ru";
        String password = "123456";
        String name = "Тестовый";

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open();
        registerPage.register(name, email, password);

        LoginPage loginPage = new LoginPage(driver);
        assertTrue("После успешной регистрации должна открыться страница входа",
                loginPage.isLoginPageDisplayed());

        String token = UserApiHelper.loginUser(email, password);
        if (token != null) {
            UserApiHelper.deleteUser(token);
        }
    }

    @Test
    @DisplayName("Ошибка при регистрации с коротким паролем")
    @Description("Проверяет, что при вводе пароля менее 6 символов появляется ошибка 'Некорректный пароль'")
    public void testRegistrationWithShortPassword() {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open();
        registerPage.register("Тестовый", "short_" + System.currentTimeMillis() + "@yandex.ru", "12345");

        assertTrue("Должна появиться ошибка 'Некорректный пароль'",
                registerPage.isPasswordErrorDisplayed());
    }
}