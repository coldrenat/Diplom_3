package praktikum.pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MainPage {
    private final WebDriver driver;
    public static final String URL = "https://stellarburgers.education-services.ru/";

    private final By loginButton = By.xpath("//button[text()='Войти в аккаунт']");
    private final By orderButton = By.xpath("//button[text()='Оформить заказ']");
    private final By profileLink = By.xpath("//p[text()='Личный Кабинет']");
    private final By bunsTab = By.xpath("//span[text()='Булки']/parent::div");
    private final By saucesTab = By.xpath("//span[text()='Соусы']/parent::div");
    private final By fillingsTab = By.xpath("//span[text()='Начинки']/parent::div");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Открыть главную страницу")
    public void open() {
        driver.get(URL);
    }

    @Step("Нажать кнопку 'Войти в аккаунт'")
    public void clickLoginButton() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    @Step("Нажать ссылку 'Личный Кабинет'")
    public void clickProfileLink() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(profileLink)).click();
    }

    @Step("Нажать вкладку 'Булки'")
    public void clickBunsTab() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(bunsTab)).click();
    }

    @Step("Нажать вкладку 'Соусы'")
    public void clickSaucesTab() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(saucesTab)).click();
    }

    @Step("Нажать вкладку 'Начинки'")
    public void clickFillingsTab() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(fillingsTab)).click();
    }

    @Step("Проверить, что вкладка 'Булки' активна")
    public boolean isBunsTabActive() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(d -> d.findElement(bunsTab).getAttribute("class").contains("current"));
        return driver.findElement(bunsTab).getAttribute("class").contains("current");
    }

    @Step("Проверить, что вкладка 'Соусы' активна")
    public boolean isSaucesTabActive() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(d -> d.findElement(saucesTab).getAttribute("class").contains("current"));
        return driver.findElement(saucesTab).getAttribute("class").contains("current");
    }

    @Step("Проверить, что вкладка 'Начинки' активна")
    public boolean isFillingsTabActive() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(d -> d.findElement(fillingsTab).getAttribute("class").contains("current"));
        return driver.findElement(fillingsTab).getAttribute("class").contains("current");
    }

    @Step("Проверить, что кнопка 'Оформить заказ' отображается")
    public boolean isOrderButtonDisplayed() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(orderButton));
        return driver.findElement(orderButton).isDisplayed();
    }
}