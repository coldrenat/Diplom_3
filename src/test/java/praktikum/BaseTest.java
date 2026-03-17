package praktikum;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;

public class BaseTest {
    protected WebDriver driver;

    @Before
    public void setUp() {
        String browser = System.getProperty("browser", "chrome");

        if ("yandex".equalsIgnoreCase(browser)) {
            String yandexPath = System.getProperty("yandex.browser.path");
            if (yandexPath == null || yandexPath.isEmpty()) {
                String os = System.getProperty("os.name").toLowerCase();
                if (os.contains("mac")) {
                    yandexPath = "/Applications/Yandex.app/Contents/MacOS/Yandex";
                } else if (os.contains("win")) {
                    yandexPath = System.getProperty("user.home")
                            + "\\AppData\\Local\\Yandex\\YandexBrowser\\Application\\browser.exe";
                } else {
                    yandexPath = "/usr/bin/yandex-browser";
                }
            }

            // Скачиваем ChromeDriver для обычного Chrome (он установлен в системе)
            WebDriverManager.chromedriver().setup();

            ChromeOptions options = new ChromeOptions();
            options.setBinary(yandexPath);
            options.addArguments("--remote-allow-origins=*");

            // Отключаем проверку совместимости версий ChromeDriver и браузера
            ChromeDriverService service = new ChromeDriverService.Builder()
                    .withBuildCheckDisabled(true)
                    .build();

            driver = new ChromeDriver(service, options);

        } else {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--remote-allow-origins=*");
            driver = new ChromeDriver(options);
        }

        driver.manage().window().maximize();
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}