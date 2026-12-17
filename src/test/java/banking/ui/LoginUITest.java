
package banking.ui;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

class LoginUITest {

    private WebDriver driver;
    private WebDriverWait wait;

    private final String BASE_URL = "http://localhost:8000";

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();

        wait = new WebDriverWait(
            driver, Duration.ofSeconds(5)
        );

        driver.get(BASE_URL + "/index.html");
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void loginPageLoadsSuccessfully() {

        assertEquals(
            "SecureBank | Login",
            driver.getTitle()
        );

        assertTrue(
            driver.findElement(By.id("username")).isDisplayed()
        );

        assertTrue(
            driver.findElement(By.id("password")).isDisplayed()
        );

        assertTrue(
            driver.findElement(By.id("role")).isDisplayed()
        );
    }

    @Test
    void emptyLoginShowsValidationMessages() {

        driver.findElement(By.id("loginForm")).submit();

        String usernameError = driver.findElement(
            By.id("usernameError")
        ).getText();

        String passwordError = driver.findElement(
            By.id("passwordError")
        ).getText();

        assertEquals("Username is required.", usernameError);
        assertEquals("Password is required.", passwordError);
    }

    @Test
    void invalidCredentialsAreRejected() {

        driver.findElement(By.id("username"))
              .sendKeys("wrongUser");

        driver.findElement(By.id("password"))
              .sendKeys("wrongPassword");

        driver.findElement(By.id("loginForm")).submit();

        String message = driver.findElement(
            By.id("loginMessage")
        ).getText();

        assertEquals(
            "Invalid username, password, or selected role.",
            message
        );

        assertTrue(driver.getCurrentUrl().endsWith("/index.html"));
    }

    @Test
    void clientCanLoginSuccessfully() {

        driver.findElement(By.id("username"))
              .sendKeys("client");

        driver.findElement(By.id("password"))
              .sendKeys("1234");

        driver.findElement(By.id("loginForm")).submit();

        wait.until(d ->
            d.getCurrentUrl().endsWith("/client-dashboard.html")
        );

        assertTrue(
            driver.getCurrentUrl().endsWith("/client-dashboard.html")
        );

        assertEquals(
            "SecureBank | Client Dashboard",
            driver.getTitle()
        );
    }

    @Test
    void adminCanLoginSuccessfully() {

        driver.findElement(By.id("username"))
              .sendKeys("admin");

        driver.findElement(By.id("password"))
              .sendKeys("admin123");

        driver.findElement(By.id("role"))
              .sendKeys("Administrator");

        driver.findElement(By.id("loginForm")).submit();

        wait.until(d ->
            d.getCurrentUrl().endsWith("/admin-dashboard.html")
        );

        assertTrue(
            driver.getCurrentUrl().endsWith("/admin-dashboard.html")
        );

        assertEquals(
            "SecureBank | Admin Dashboard",
            driver.getTitle()
        );
    }

    @Test
    void clientCannotLoginUsingAdminCredentials() {

        driver.findElement(By.id("username"))
              .sendKeys("admin");

        driver.findElement(By.id("password"))
              .sendKeys("admin123");

        driver.findElement(By.id("role"))
              .sendKeys("Client");

        driver.findElement(By.id("loginForm")).submit();

        String message = driver.findElement(
            By.id("loginMessage")
        ).getText();

        assertEquals(
            "Invalid username, password, or selected role.",
            message
        );
    }
}
