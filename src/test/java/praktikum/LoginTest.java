package praktikum;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import praktikum.api.UserApiHelper;
import praktikum.pageobject.*;
import static org.junit.Assert.assertTrue;

public class LoginTest extends BaseTest {

    private final String email = "login_test_" + System.currentTimeMillis() + "@yandex.ru";
    private final String password = "123456";
    private final String name = "Тестовый";
    private String accessToken;

    @Before
    public void createUser() throws Exception {
        accessToken = UserApiHelper.registerUser(email, password, name);
    }

    @Test
    @DisplayName("Вход по кнопке 'Войти в аккаунт' на главной")
    @Description("Проверяет вход через кнопку 'Войти в аккаунт' на главной странице")
    public void testLoginFromMainPageButton() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickLoginButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);

        assertTrue("После входа должна появиться кнопка 'Оформить заказ'",
                mainPage.isOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Вход через кнопку 'Личный кабинет'")
    @Description("Проверяет вход через кнопку 'Личный Кабинет' в хедере")
    public void testLoginFromProfileLink() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickProfileLink();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);

        assertTrue("После входа должна появиться кнопка 'Оформить заказ'",
                mainPage.isOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    @Description("Проверяет вход через ссылку 'Войти' на странице регистрации")
    public void testLoginFromRegisterPage() {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open();
        registerPage.clickLoginLink();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);

        MainPage mainPage = new MainPage(driver);
        assertTrue("После входа должна появиться кнопка 'Оформить заказ'",
                mainPage.isOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    @Description("Проверяет вход через ссылку 'Войти' на странице восстановления пароля")
    public void testLoginFromForgotPasswordPage() {
        ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage(driver);
        forgotPasswordPage.open();
        forgotPasswordPage.clickLoginLink();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);

        MainPage mainPage = new MainPage(driver);
        assertTrue("После входа должна появиться кнопка 'Оформить заказ'",
                mainPage.isOrderButtonDisplayed());
    }

    @After
    public void deleteUser() throws Exception {
        if (accessToken != null) {
            UserApiHelper.deleteUser(accessToken);
        }
    }
}