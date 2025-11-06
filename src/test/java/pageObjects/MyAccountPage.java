package pageObjects;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MyAccountPage extends BasePage {
	
	WebDriver driver;

    public MyAccountPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }
    
    
    // Example locator: adjust to your actual app
    @FindBy(xpath = "//button[@id='headlessui-menu-button-:ru:']")  
    private WebElement profile;
    
    //Locate for Logout
    @FindBy (xpath ="//div[@class='flex-1 flex flex-col gap-4']//h3[@class='font-semibold'][normalize-space()='Logout']")
    private WebElement lnkLogout;
    
    

    // Method to validate profile button

    public boolean isProfileButtonPresent() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(profile));
            return profile.isDisplayed();
        } catch (NoSuchElementException | TimeoutException e) {
            return false;
        }
    }


     // Method to click the logout link
    public void clickLogout() {
     lnkLogout.click();
    }    
    

}

