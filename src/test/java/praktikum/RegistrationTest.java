package praktikum;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Test;
// Добавь правильный пакет — посмотри, где лежат твои Page Object классы:
import praktikum.pageobject.RegisterPage;
import praktikum.pageobject.LoginPage;

import static org.junit.Assert.assertTrue;

public class RegistrationTest extends BaseTest {

    private String token;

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

        token = UserApiHelper.loginUser(email, password);
    }

    @Test
    @DisplayName("Ошибка регистрации с коротким паролем")
    @Description("Проверяет, что при регистрации с паролем менее 6 символов отображается ошибка")
    public void testRegistrationWithShortPassword() throws Exception {
        String email = "test_" + System.currentTimeMillis() + "@yandex.ru";
        String password = "12345";
        String name = "Тестовый";

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open();
        registerPage.register(name, email, password);

        assertTrue("Должна отображаться ошибка о некорректном пароле",
                registerPage.isPasswordErrorDisplayed());
    }

    @After
    public void tearDown() {
        if (token != null) {
            try {
                UserApiHelper.deleteUser(token);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}