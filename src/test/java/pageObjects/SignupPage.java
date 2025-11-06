package pageObjects;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.ConfigReader;  // ✅ Added for config file integration

public class SignupPage extends BasePage {

    public SignupPage(WebDriver driver) {
        super(driver); // BasePage handles PageFactory.initElements and WebDriverWait
    }

    // ---------- Locators ----------
    @FindBy(xpath = "//button[normalize-space()='Close']")
    private WebElement btnClose;

    @FindBy(xpath = "//a[normalize-space()='Log In']")
    private WebElement btnLogin;

    @FindBy(xpath = "//a[normalize-space()='Sign Up']")
    private WebElement btnSignup;

    @FindBy(xpath = "//input[@placeholder='Invite code/link']")
    private WebElement txtInviteLink;

    @FindBy(xpath = "//button[normalize-space()='Submit']")
    private WebElement btnSubmit;

    @FindBy(xpath = "//input[@placeholder='Enter your email']")
    private WebElement txtEmail;

    @FindBy(xpath = "//input[@placeholder='Enter your password']")
    private WebElement txtPassword;

    @FindBy(xpath = "//input[@placeholder='Repeat Password']")
    private WebElement txtRepeatPassword;

    @FindBy(xpath = "//button[normalize-space()='Sign Up']")
    private WebElement btnSignUp;

    // ---------- Popup Handling ----------
    public void clickCloseIfPresent() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement closeBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Close']")));
            closeBtn.click();
            System.out.println("✅ Popup closed successfully.");
        } catch (TimeoutException e) {
            System.out.println("ℹ️ No popup appeared.");
        } catch (Exception e) {
            System.out.println("⚠️ Error closing popup: " + e.getMessage());
        }
    }

    // ---------- Page Actions ----------
    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(btnLogin)).click();
        System.out.println("✅ Login button clicked — login modal should open now.");
    }

    public void clickSignup() {
        try {
            // Step 1: Ensure Login modal is open
            clickLogin();

            // Step 2: Wait for "Sign Up" to appear inside the modal
            WebElement signupLink = new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.elementToBeClickable(btnSignup));
            signupLink.click();
            System.out.println("✅ Sign Up button clicked successfully (inside login modal).");
        } catch (TimeoutException e) {
            System.out.println("❌ Sign Up link not found after opening login modal.");
            e.printStackTrace();
        }
    }

    public void enterInvitelink(String inviteLink) {
        wait.until(ExpectedConditions.visibilityOf(txtInviteLink));
        txtInviteLink.clear();
        txtInviteLink.sendKeys(inviteLink);
    }

    public void clickSubmit() {
        wait.until(ExpectedConditions.elementToBeClickable(btnSubmit)).click();
    }

    public void enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOf(txtEmail));
        txtEmail.clear();
        txtEmail.sendKeys(email);
    }

    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOf(txtPassword));
        txtPassword.clear();
        txtPassword.sendKeys(password);
    }

    public void enterRepeatPassword(String password) {
        wait.until(ExpectedConditions.visibilityOf(txtRepeatPassword));
        txtRepeatPassword.clear();
        txtRepeatPassword.sendKeys(password);
    }

    public void clickSignUp() {
        wait.until(ExpectedConditions.elementToBeClickable(btnSignUp)).click();
    }

    // ---------- Validation ----------
    public boolean isSignupPageDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(txtEmail)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // ---------- Combined Action ----------
    public void completeSignup() {
        clickCloseIfPresent();  // Close popup if any
        clickSignup();          // Opens login modal and clicks Sign Up

        // ✅ Fetch values dynamically from config.properties
        String inviteCode = ConfigReader.get("invite.code");
        String email = ConfigReader.get("signup.email");
        String password = ConfigReader.get("signup.password");
        String confirmPassword = ConfigReader.get("signup.confirmPassword");

        // Fill signup form
        enterInvitelink(inviteCode);
        clickSubmit();
        enterEmail(email);
        enterPassword(password);
        enterRepeatPassword(confirmPassword);
        clickSignUp();

        System.out.println("✅ Signup form submitted successfully using config values.");
    }
}
