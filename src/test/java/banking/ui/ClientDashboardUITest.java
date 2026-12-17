package banking.ui;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ClientDashboardUITest {

    private WebDriver driver;
    private WebDriverWait wait;

    private final String BASE_URL = "http://localhost:8000";

    @BeforeEach
    void setUp() {

        ChromeOptions options = new ChromeOptions();

        // Disable password manager, save-password bubble and breach warning
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        prefs.put("password_manager.leak_detection", false);
        options.setExperimentalOption("prefs", prefs);

        options.addArguments(
            "--incognito",
            "--disable-features=PasswordLeakDetection,SafetyCheckPasswords,PasswordCheck",
            "--disable-save-password-bubble",
            "--disable-notifications",
            "--disable-infobars",
            "--no-first-run",
            "--no-default-browser-check",
            "--remote-allow-origins=*",
            "--disable-dev-shm-usage"
        );

        // Hides the "Chrome is being controlled by automated software" bar
        options.setExperimentalOption(
            "excludeSwitches",
            new String[]{"enable-automation"}
        );

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get(BASE_URL + "/index.html");

        // Login as a client
        driver.findElement(By.id("username")).sendKeys("client");
        driver.findElement(By.id("password")).sendKeys("1234");
        driver.findElement(By.id("loginForm")).submit();

        wait.until(d -> d.getCurrentUrl().endsWith("/client-dashboard.html"));
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // ---------- Helpers ----------

    private void openAction(String action) {
        wait.until(ExpectedConditions.elementToBeClickable(
            By.cssSelector("[data-open='" + action + "']"))).click();

        // Wait until the form/statement is actually rendered
        if (!action.equals("statement")) {
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("operationForm")));
        }
    }

    private void submitOperation() {
        wait.until(ExpectedConditions.elementToBeClickable(
            By.cssSelector("#operationForm button[type='submit']"))).click();
    }

    private String balanceText() {
        return driver.findElement(By.id("balance")).getText();
    }

    private String waitForMessage() {
        wait.until(d ->
            !d.findElement(By.id("operationMessage")).getText().isBlank());
        return driver.findElement(By.id("operationMessage")).getText();
    }

    // TEST 1: Dashboard loads
    @Test
    void clientDashboardLoadsSuccessfully() {

        assertEquals("SecureBank | Client Dashboard", driver.getTitle());

        assertTrue(driver.findElement(By.id("balance")).isDisplayed());
        assertTrue(driver.findElement(By.id("clientStatus")).isDisplayed());

        assertEquals("$1,000.00", balanceText());
    }

    // TEST 2: Deposit
    @Test
    void depositIncreasesBalance() {

        openAction("deposit");

        driver.findElement(By.id("amount")).sendKeys("200");
        submitOperation();

        wait.until(d -> "$1,200.00".equals(balanceText()));

        assertEquals("Deposit successful.", waitForMessage());
    }

    // TEST 3: Withdrawal
    @Test
    void withdrawDecreasesBalance() {

        openAction("withdraw");

        driver.findElement(By.id("amount")).sendKeys("300");
        submitOperation();

        wait.until(d -> "$700.00".equals(balanceText()));

        assertEquals("Withdraw successful.", waitForMessage());
    }

    // TEST 4: Withdrawal greater than balance
    @Test
    void withdrawalGreaterThanBalanceIsRejected() {

        openAction("withdraw");

        driver.findElement(By.id("amount")).sendKeys("1500");
        submitOperation();

        assertEquals("Insufficient funds.", waitForMessage());
        assertEquals("$1,000.00", balanceText());
    }

    // TEST 5: Invalid transfer recipient
    @Test
    void invalidTransferRecipientIsRejected() {

        openAction("transfer");

        driver.findElement(By.id("amount")).sendKeys("100");

        WebElement target = driver.findElement(By.id("target"));
        target.sendKeys("12345");

        assertEquals("12345", target.getAttribute("value"));

        // The form must have novalidate so our JS handles validation
        WebElement form = driver.findElement(By.id("operationForm"));
        Boolean noValidate = (Boolean) ((JavascriptExecutor) driver)
            .executeScript("return arguments[0].noValidate;", form);
        assertTrue(noValidate);

        submitOperation();

        assertEquals(
            "Enter a valid 9-digit recipient account.",
            waitForMessage()
        );
        assertEquals("$1,000.00", balanceText());
    }

    // TEST 6: Valid transfer
    @Test
    void validTransferDecreasesBalance() {

        openAction("transfer");

        driver.findElement(By.id("amount")).sendKeys("100");
        driver.findElement(By.id("target")).sendKeys("987654321");

        submitOperation();

        wait.until(d -> "$900.00".equals(balanceText()));

        assertEquals("Transfer successful.", waitForMessage());
    }

    // TEST 7: Account statement
    @Test
    void statementDisplaysAccountInformation() {

        openAction("statement");

        WebElement actionArea = driver.findElement(By.id("actionArea"));

        assertTrue(actionArea.getText().contains("Account statement"));
        assertTrue(actionArea.getText().contains("123456789"));
        assertTrue(actionArea.getText().contains("$1,000.00"));
    }
    
    
    // TEST 8: Deposit zero amount
    @Test
    void zeroDepositIsRejected() {

        openAction("deposit");

        driver.findElement(By.id("amount")).sendKeys("0");
        submitOperation();

        assertEquals(
            "Enter an amount greater than zero.",
            waitForMessage()
        );

        assertEquals("$1,000.00", balanceText());
    }

    // TEST 9: Deposit negative amount
    @Test
    void negativeDepositIsRejected() {

        openAction("deposit");

        driver.findElement(By.id("amount")).sendKeys("-100");
        submitOperation();

        assertEquals(
            "Enter an amount greater than zero.",
            waitForMessage()
        );

        assertEquals("$1,000.00", balanceText());
    }

    // TEST 10: Withdraw zero amount
    @Test
    void zeroWithdrawalIsRejected() {

        openAction("withdraw");

        driver.findElement(By.id("amount")).sendKeys("0");
        submitOperation();

        assertEquals(
            "Enter an amount greater than zero.",
            waitForMessage()
        );

        assertEquals("$1,000.00", balanceText());
    }

    // TEST 11: Withdraw negative amount
    @Test
    void negativeWithdrawalIsRejected() {

        openAction("withdraw");

        driver.findElement(By.id("amount")).sendKeys("-100");
        submitOperation();

        assertEquals(
            "Enter an amount greater than zero.",
            waitForMessage()
        );

        assertEquals("$1,000.00", balanceText());
    }

}