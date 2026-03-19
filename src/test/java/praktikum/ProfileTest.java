package praktikum;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import praktikum.api.UserApiHelper;
import praktikum.pageobject.*;
import static org.junit.Assert.assertTrue;

public class ProfileTest extends BaseTest {

    private final String email = "profile_test_" + System.currentTimeMillis() + "@yandex.ru";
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
    @DisplayName("Переход в личный кабинет")
    @Description("Проверяет, что авторизованный пользователь может перейти в личный кабинет")
    public void testNavigateToProfile() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickProfileLink();

        ProfilePage profilePage = new ProfilePage(driver);
        assertTrue("Должна отобразиться страница профиля",
                profilePage.isProfilePageDisplayed());
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор по ссылке 'Конструктор'")
    @Description("Проверяет переход на главную по клику на ссылку 'Конструктор' в хедере из личного кабинета")
    public void testGoToConstructorFromProfileByLink() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickProfileLink();

        ProfilePage profilePage = new ProfilePage(driver);
        profilePage.isProfilePageDisplayed();
        profilePage.clickConstructorLink();

        assertTrue("Должна отобразиться кнопка 'Оформить заказ' на главной",
                mainPage.isOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор по клику на логотип")
    @Description("Проверяет переход на главную по клику на логотип Stellar Burgers из личного кабинета")
    public void testGoToConstructorFromProfileByLogo() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickProfileLink();

        ProfilePage profilePage = new ProfilePage(driver);
        profilePage.isProfilePageDisplayed();
        profilePage.clickLogo();

        assertTrue("Должна отобразиться кнопка 'Оформить заказ' на главной",
                mainPage.isOrderButtonDisplayed());
    }

    @After
    public void deleteUser() throws Exception {
        if (accessToken != null) {
            UserApiHelper.deleteUser(accessToken);
        }
    }
}