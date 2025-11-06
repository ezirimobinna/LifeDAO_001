package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC_LoginTest extends BaseClass {

    @Test(groups = {"Sanity", "Master"})
    public void verify_login() {
        logger.info("******** Starting TC_LoginTest ********");

        try {
            LoginPage lp = new LoginPage(driver);
            logger.info("Login Page loaded.");

            // ✅ Close popup safely if it appears
            lp.clickCloseIfPresent();
            logger.info("Popup closed successfully (if any was present).");

            // Click login
            lp.clicklogin();

            // Enter credentials
            lp.setEmail(p.getProperty("email"));
            lp.setPassword(p.getProperty("password"));
            lp.clicksubmit();
            logger.info("Submitted login credentials.");

            // Verify login success
            MyAccountPage myAcc = new MyAccountPage(driver);
            boolean loggedIn = myAcc.isProfileButtonPresent();

            Assert.assertTrue(loggedIn, "Login failed — My Account page not displayed.");
            logger.info("Login verified successfully. User is on My Account page.");

        } catch (Exception e) {
            logger.error("Login test failed: " + e.getMessage());
            Assert.fail("Login test failed due to exception.");
        }

        logger.info("******** Finished TC_LoginTest ********");
    }
}
