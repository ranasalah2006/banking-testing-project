
package banking.ui;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

class AdminDashboardUITest {

    private WebDriver driver;
    private WebDriverWait wait;

    private final String BASE_URL = "http://localhost:8000";

    @BeforeEach
    void setUp() {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get(BASE_URL + "/index.html");

        // Login as administrator
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("admin123");

        driver.findElement(By.id("role")).sendKeys("admin");

        driver.findElement(By.id("loginForm")).submit();

        wait.until(d ->
            d.getCurrentUrl().endsWith("/admin-dashboard.html")
        );
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    private WebElement accountRow(String accountNumber) {
        return driver.findElement(By.xpath(
            "//tr[td[2][normalize-space()='" + accountNumber + "']]"
        ));
    }

    private String accountStatus(String accountNumber) {
        return accountRow(accountNumber)
            .findElement(By.cssSelector(".status-text"))
            .getText();
    }

    private void clickAction(String accountNumber, String action) {

        WebElement button = accountRow(accountNumber)
            .findElement(By.cssSelector(
                "button[data-action='" + action + "']"
            ));

        button.click();
    }

    // TEST 1: Dashboard loads
    @Test
    void adminDashboardLoadsSuccessfully() {

        assertEquals("SecureBank | Admin Dashboard", driver.getTitle());

        assertTrue(driver.findElement(By.id("accountSearch")).isDisplayed());
        assertTrue(driver.findElement(By.id("accountRows")).isDisplayed());

        assertEquals("4",
            driver.findElement(By.id("totalAccounts")).getText());
    }

    // TEST 2: Search account
    @Test
    void adminCanSearchForAccount() {

        driver.findElement(By.id("accountSearch")).sendKeys("Maya");

        assertEquals(1,
            driver.findElements(By.cssSelector("#accountRows tr")).size());

        assertTrue(
            driver.findElement(By.id("accountRows"))
                .getText().contains("Maya Hassan")
        );
    }

    // TEST 3: Verify an unverified account
    @Test
    void adminCanVerifyAccount() {

        assertEquals("Unverified", accountStatus("223456789"));

        clickAction("223456789", "Verify");

        assertEquals("Verified", accountStatus("223456789"));

        assertTrue(
            driver.findElement(By.id("adminMessage"))
                .getText().contains("now Verified")
        );
    }

    // TEST 4: Suspend a verified account
    @Test
    void adminCanSuspendAccount() {

        assertEquals("Verified", accountStatus("123456789"));

        clickAction("123456789", "Violation");

        assertEquals("Suspended", accountStatus("123456789"));
    }

    // TEST 5: Approve an appeal
    @Test
    void adminCanApproveAppeal() {

        assertEquals("Suspended", accountStatus("323456789"));

        clickAction("323456789", "Appeal");

        assertEquals("Verified", accountStatus("323456789"));
    }

    // TEST 6: Close an account
    @Test
    void adminCanCloseAccount() {

        assertEquals("Verified", accountStatus("123456789"));

        clickAction("123456789", "AdminAction");

        assertEquals("Closed", accountStatus("123456789"));
    }

    // TEST 7: Closed account cannot be modified
    @Test
    void closedAccountHasNoAvailableActions() {

        assertEquals("Closed", accountStatus("423456789"));

        WebElement row = accountRow("423456789");

        assertTrue(
            row.findElements(By.cssSelector("button[data-action]")).isEmpty()
        );
    }
}
