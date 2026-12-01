package tests.examples;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import helpers.Attach;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.Map;

import static com.codeborne.selenide.Selenide.closeWebDriver;

public class TestBase {

    @BeforeEach
    void addListener() {
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(true));
    }

    @BeforeAll
    static void beforeAll() {
        Configuration.baseUrl = System.getProperty("baseUrl", "https://www.red-soft.ru/ru/");
        Configuration.browser = System.getProperty("browser", "chrome");
        Configuration.headless = Boolean.parseBoolean(System.getProperty("headless", "false"));
        Configuration.browserSize = System.getProperty("browserSize", "1920x1080");
        Configuration.timeout = 15000;

        // --- НОВАЯ ЛОГИКА СБОРКИ REMOTE URL ---
        // 1. Получаем хост (например, "selenoid.qa.guru") из параметра Jenkins
        String remoteHost = System.getProperty("remote");

        // 2. Получаем логин и пароль из скрытого свойства Gradle
        String credentials = System.getProperty("selenoidCredentials");

        if (remoteHost != null && !remoteHost.isEmpty()) {
            // Если хост передан, собираем URL
            if (credentials != null && !credentials.isEmpty()) {
                // https://user1:1234@selenoid.qa.guru/wd/hub
                Configuration.remote = "https://" + credentials + "@" + remoteHost + "/wd/hub";
            } else {
                // Если это локальный запуск и пароля нет
                Configuration.remote = "https://" + remoteHost + "/wd/hub";
            }
        }
        // --------------------------------------

        String browserVersion = System.getProperty("browser_version");
        if (browserVersion != null && !browserVersion.isEmpty() && !browserVersion.equalsIgnoreCase("latest")) {
            Configuration.browserVersion = browserVersion;
        }

        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--disable-dev-shm-usage", "--no-sandbox");
        chromeOptions.setCapability("se:cdpEnabled", false);
        chromeOptions.setCapability("selenoid:options", Map.of(
                "enableVNC", true,
                "enableVideo", true
        ));
        Configuration.browserCapabilities = chromeOptions;
    }

    @AfterEach
    void addAttachments() {
        Attach.screenshotAs("Last screenshot");
        Attach.pageSource();
        Attach.addVideo();
        closeWebDriver();
    }
}