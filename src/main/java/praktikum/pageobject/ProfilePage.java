package praktikum.pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ProfilePage {
    private final WebDriver driver;

    private final By profileLabel = By.xpath("//a[contains(@class,'Account_link') and text()='Профиль']");
    private final By logoutButton = By.xpath("//button[text()='Выход']");
    private final By constructorLink = By.xpath("//p[text()='Конструктор']");
    private final By logo = By.xpath("//div[contains(@class,'AppHeader_header__logo')]/a");

    public ProfilePage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Проверить, что страница профиля отображается")
    public boolean isProfilePageDisplayed() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(profileLabel));
        return driver.findElement(profileLabel).isDisplayed();
    }

    @Step("Нажать кнопку 'Выход'")
    public void clickLogout() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
    }

    @Step("Нажать ссылку 'Конструктор'")
    public void clickConstructorLink() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(constructorLink)).click();
    }

    @Step("Нажать на логотип Stellar Burgers")
    public void clickLogo() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(logo)).click();
    }
}