package pageObjects;

import java.time.Duration;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class VerificationPage extends BasePage {

    private WebDriver driver;
    private WebDriverWait wait;

    // ✅ Constructor
    public VerificationPage(WebDriver driver) {
        super(driver);  // <-- call BasePage constructor
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ✅ Locators
    @FindBy(xpath = "//h1[contains(text(),'Verify your account')]")
    private WebElement verifyYourAccountHeading;

    @FindBy(xpath = "//button[normalize-space()='Resend link']")
    private WebElement resendLink;

    // ✅ Page validation
    public boolean isVerificationPageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(verifyYourAccountHeading));
            return verifyYourAccountHeading.isDisplayed();
        } catch (TimeoutException e) {
            System.out.println("Verification page not displayed: " + e.getMessage());
            return false;
        }
    }

    // ✅ Actions
    public void clickResendLink() {
        wait.until(ExpectedConditions.elementToBeClickable(resendLink));
        resendLink.click();
    }
}
