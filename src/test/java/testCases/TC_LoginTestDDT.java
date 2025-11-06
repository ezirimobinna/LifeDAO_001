package testCases;

import java.time.Duration;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC_LoginTestDDT extends BaseClass {

    @Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class, groups = "Datadriven")
    public void verify_loginDDT(String email, String pwd, String exp) {

        logger.info("******** Starting TC_LoginTestDDT *********");

        try {
            LoginPage lp = new LoginPage(driver);
            logger.info("Login Page initialized.");

            // ✅ Close popup if it appears (important before login)
            lp.clickCloseIfPresent();
            logger.info("Popup closed successfully (if any was present).");

            // ✅ Click Login to open form
            lp.clicklogin();

            // ✅ Enter email if provided
            if (email != null && !email.trim().isEmpty()) {
                lp.setEmail(email);
            }

            // ✅ Enter password if provided
            if (pwd != null && !pwd.trim().isEmpty()) {
                lp.setPassword(pwd);
            }

            // ✅ Case: both fields blank
            if ((email == null || email.trim().isEmpty()) &&
                (pwd == null || pwd.trim().isEmpty())) {

                logger.warn("Both email and password are blank.");
                Assert.assertTrue(!lp.isLoginButtonEnabled(),
                        "Login button should be disabled when both fields are blank.");
                return;
            }

            // ✅ Only click submit if enabled
            if (lp.isLoginButtonEnabled()) {
                lp.clicksubmit();
                logger.info("Login button clicked.");
            } else {
                logger.warn("Login button disabled due to missing inputs.");
                Assert.assertTrue(exp.equalsIgnoreCase("Invalid"),
                        "Expected Invalid when login button is disabled.");
                return;
            }

            // ✅ Check for My Account page (successful login)
            MyAccountPage mop = new MyAccountPage(driver);
            boolean targetPage = mop.isProfileButtonPresent();

            // ✅ If login failed, capture and log error
            if (!targetPage) {
                String err = lp.getVisibleErrorText(Duration.ofSeconds(8));

                try {
                    WebElement errEl = lp.waitForAnyError(Duration.ofSeconds(3));
                    if (errEl != null) {
                        Thread.sleep(500);
                        captureScreen("Login_Invalid_" + 
                            (err != null ? err.replaceAll("\\s+", "_") : "Unknown"));
                    }
                } catch (Exception e) {
                    logger.warn("Could not capture error element: " + e.getMessage());
                    captureScreen("Login_Invalid_NoToast_" + System.currentTimeMillis());
                }

                logger.info("Login error shown: " + (err != null ? err : "No error text found."));
            }

            // ✅ Validation logic
            if (exp.equalsIgnoreCase("Valid")) {
                if (targetPage) {
                    logger.info("Login success as expected.");
                    Assert.assertTrue(true);
                } else {
                    Assert.fail("Login failed but expected success.");
                }
            } else if (exp.equalsIgnoreCase("Invalid")) {
                if (targetPage) {
                    Assert.fail("Login succeeded but expected failure.");
                } else {
                    logger.info("Login failed as expected.");
                    Assert.assertTrue(true);
                }
            }

        } catch (Exception e) {
            logger.error("Exception during DDT login test: " + e.getMessage());
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }

        logger.info("******** Finished TC_LoginTestDDT *********");
    }

    // ✅ Post-condition: Logout if logged in
    @AfterMethod
    public void logoutIfLoggedIn() {
        try {
            MyAccountPage mop = new MyAccountPage(driver);
            if (mop.isProfileButtonPresent()) {
                mop.clickLogout();
                logger.info("Logged out successfully after test case.");
            }
        } catch (Exception e) {
            logger.info("No logout needed (user was not logged in).");
        }
    }
}
