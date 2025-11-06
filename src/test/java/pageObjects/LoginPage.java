package pageObjects;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // ===== Locators (unchanged) =====
    @FindBy(xpath = "//button[normalize-space()='Close']")
    private WebElement btnClose;

    @FindBy(xpath = "//a[normalize-space()='Log In']")
    private WebElement btnLogin;

    @FindBy(xpath = "//input[@placeholder='Enter your email']")
    private WebElement txtEmail;

    @FindBy(xpath = "//input[@placeholder='Enter your password']")
    private WebElement txtPassword;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement btnSubmit;

    // Common error message div
    @FindBy(xpath = "//body/div[@id='root']/div[2]")
    private WebElement errorMessage;

    // ===== Actions =====

    public void clickclose() {
        btnClose.click();
    }

    public void clicklogin() {
        btnLogin.click();
    }

    public void setEmail(String exp) {
        txtEmail.sendKeys(exp);
    }

    public void setPassword(String pwd) {
        txtPassword.sendKeys(pwd);
    }

    public void clicksubmit() {
        btnSubmit.click();
    }

    public boolean isLoginButtonEnabled() {
        return btnSubmit.isEnabled();
    }

    // ===== Error handling =====
    public WebElement waitForAnyError(Duration timeout) {
        try {
            return new WebDriverWait(driver, timeout)
                    .until(ExpectedConditions.visibilityOf(errorMessage));
        } catch (Exception e) {
            return null;
        }
    }

    public String getVisibleErrorText(Duration timeout) {
        WebElement err = waitForAnyError(timeout);
        return (err != null) ? err.getText() : null;
    }

    // ===== Popup handling =====

    /**
     * Close popup safely if it appears within the given timeout.
     */
    public void clickCloseIfPresent(Duration timeout) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, timeout);
            WebElement closeBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(btnClose)
            );
            closeBtn.click();
            System.out.println("Popup closed successfully.");
        } catch (TimeoutException e) {
            System.out.println("No popup appeared within " + timeout.getSeconds() + "s.");
        } catch (Exception e) {
            System.out.println("Error closing popup: " + e.getMessage());
        }
    }

    /**
     * Overloaded version — uses a default timeout of 5 seconds.
     */
    public void clickCloseIfPresent() {
        clickCloseIfPresent(Duration.ofSeconds(5));
    }

	
}
