package praktikum;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import praktikum.pageobject.MainPage;
import static org.junit.Assert.assertTrue;

public class ConstructorTest extends BaseTest {

    @Test
    @DisplayName("Переход к разделу 'Соусы'")
    @Description("Проверяет, что при клике на вкладку 'Соусы' она становится активной")
    public void testSaucesTab() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickSaucesTab();

        assertTrue("Вкладка 'Соусы' должна стать активной",
                mainPage.isSaucesTabActive());
    }

    @Test
    @DisplayName("Переход к разделу 'Начинки'")
    @Description("Проверяет, что при клике на вкладку 'Начинки' она становится активной")
    public void testFillingsTab() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickFillingsTab();

        assertTrue("Вкладка 'Начинки' должна стать активной",
                mainPage.isFillingsTabActive());
    }

    @Test
    @DisplayName("Переход к разделу 'Булки'")
    @Description("Проверяет, что при клике на вкладку 'Булки' она становится активной после переключения на другую вкладку")
    public void testBunsTab() {
        MainPage mainPage = new MainPage(driver);
        mainPage.open();
        mainPage.clickFillingsTab();
        mainPage.clickBunsTab();

        assertTrue("Вкладка 'Булки' должна стать активной",
                mainPage.isBunsTabActive());
    }
}