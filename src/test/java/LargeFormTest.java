import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import pages.LargeFormPage;
import pages.SubmittedFormPage;

public class LargeFormTest {

    private static final Logger log = LogManager.getLogger(LargeFormTest.class);

    private static final String BASE_URL = System.getProperty("base.url",
            "https://the-internet.herokuapp.com");

    private static final String LOGIN = System.getProperty("login", "it@test.com");
    private static final String PASSWORD = System.getProperty("password", "Secret123");
    private static final String CONFIRM_PASSWORD = System.getProperty("confirmPassword", "Secret123");

    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        String browser = System.getProperty("browser", "chrome");
        driver = WebDriverFactory.create(browser);
        log.info("Браузер запущен: " + browser);
    }

    @AfterEach
    public void close() {
        if (driver != null) {
            driver.quit();
        }
        log.info("Браузер закрыт");
    }

    @Test
    public void largeFormTest() {
        log.info("=== Заполнение формы ===");
        LargeFormPage formPage = new LargeFormPage(driver);
        formPage.open(BASE_URL + "/large_form");
        log.info("Открыта страница: " + BASE_URL + "/large_form");

        Assertions.assertEquals(PASSWORD, CONFIRM_PASSWORD,
                "Пароль и его подтверждение не совпадают");
        log.info("Пароль и подтверждение совпадают");

        formPage.enterFirstName("Ivan");
        formPage.enterLastName("Testov");
        formPage.enterEmail(LOGIN);
        formPage.enterPassword(PASSWORD);
        formPage.enterNickname("tester");
        formPage.enterBirthday("1995-06-15");
        formPage.enterAge("30");
        formPage.selectCountry("de");
        formPage.selectLanguages("English", "German");
        formPage.enterBio("Java test automation");
        formPage.selectContactByValue("phone");
        formPage.checkInterest("testing");
        formPage.checkInterest("automation");
        formPage.setExperience("8");
        formPage.setColor("#00ff00");
        formPage.acceptTerms();
        log.info("Все поля формы заполнены");

        formPage.submit();
        log.info("Форма отправлена");

        SubmittedFormPage resultPage = new SubmittedFormPage(driver);
        resultPage.assertSubmittedValue("first_name", "Ivan");
        resultPage.assertSubmittedValue("last_name", "Testov");
        resultPage.assertSubmittedValue("email", LOGIN);
        resultPage.assertSubmittedValue("nickname", "tester");
        resultPage.assertSubmittedValue("birthday", "1995-06-15");
        resultPage.assertSubmittedValue("age", "30");
        resultPage.assertSubmittedValue("country", "de");
        resultPage.assertSubmittedValue("languages", "English, German");
        resultPage.assertSubmittedValue("bio", "Java test automation");
        resultPage.assertSubmittedValue("contact", "phone");
        resultPage.assertSubmittedValue("interests", "testing, automation");
        resultPage.assertSubmittedValue("experience", "8");
        resultPage.assertSubmittedValue("color", "#00ff00");
        resultPage.assertSubmittedValue("terms", "accepted");
        log.info("Все введённые данные корректно отобразились на странице результата");
    }
}
