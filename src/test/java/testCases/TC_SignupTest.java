package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.SignupPage;
import testBase.BaseClass;

public class TC_SignupTest extends BaseClass {

    @Test(groups = {"Sanity", "Master"})
    public void verify_signup() {
        logger.info("******** Starting TC_SignupTest *******");

        try {
            SignupPage sp = new SignupPage(driver);
            sp.clickCloseIfPresent();
            sp.completeSignup(); // ✅ Everything fetched from config

            Assert.assertTrue(sp.isSignupPageDisplayed(), "Signup failed or page not loaded.");
            logger.info("✅ Signup successful and signup page displayed.");

        } catch (Exception e) {
            logger.error("❌ Signup test failed due to exception: " + e.getMessage(), e);
            e.printStackTrace();
            Assert.fail("Signup test failed — check console for stack trace.");
        }

        logger.info("******** Finished TC_SignupTest *******");
    }
}
