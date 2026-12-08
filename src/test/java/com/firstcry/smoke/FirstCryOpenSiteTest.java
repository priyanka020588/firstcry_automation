package com.firstcry.smoke;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class FirstCryOpenSiteTest {

  private static final String BASE_URL = "https://www.firstcry.com/";
  private static final String LOGIN_URL = "https://www.firstcry.com/m/login?URL=https://www.firstcry.com/";

  @Test
  public void opensFirstCryHomePageAndLogsIn() throws IOException {
    Properties credentials = loadCredentials();

    // strings are created for mobile and otp required for login, these has to be provided by user
    String mobile = firstNonBlank(
        System.getProperty("mobile"),
        credentials.getProperty("mobile"));
    String otp = firstNonBlank(
        System.getProperty("otp"),
        credentials.getProperty("otp"));

        //assertions are created to check if the mobile and otp are not blank

    Assert.assertFalse(mobile.isBlank(),
        "Set mobile in src/test/resources/credentials.properties or -Dmobile=...");
    Assert.assertFalse(otp.isBlank(),
        "Set otp in src/test/resources/credentials.properties or -Dotp=...");
// playwright object is created (it starts the playwright engine)

    try (Playwright playwright = Playwright.create()) {
        // browser is launched
      Browser browser = playwright.chromium().launch(
        //headless is set to false to see the browser in action
          new BrowserType.LaunchOptions().setHeadless(false));
      try {
        // new page is created
        var page = browser.newPage();
        // navigate to the base url
        page.navigate(BASE_URL);
        //assertions are created to check if the title contains firstcry
        Assert.assertTrue(
            page.title().toLowerCase().contains("firstcry"),
            "Title was: " + page.title());
            // navigate to the login url
        page.navigate(LOGIN_URL);
        // fill the mobile number in the mobile number field
        page.getByPlaceholder("Enter Your Mobile No.").fill(mobile);
        // click on the continue button
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("CONTINUE")).click();

        // wait for the otp field is visible
        Locator otpField = page.getByPlaceholder("Enter OTP");
        otpField.waitFor();
        // fill the otp in the otp field
        otpField.fill(otp);

        // click on the verify button
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("VERIFY")).click();

        Locator logout = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Logout"));
        logout.waitFor();
        Assert.assertTrue(logout.isVisible(), "Logout link should appear after login");
      } finally {
        //closing the browser
        browser.close();
      }
    }
  }

  private static Properties loadCredentials() throws IOException {
    Properties properties = new Properties();
    try (InputStream in = FirstCryOpenSiteTest.class.getClassLoader()
        .getResourceAsStream("credentials.properties")) {
      if (in == null) {
        throw new IllegalStateException(
            "Missing credentials.properties. Copy credentials.properties.example to "
                + "src/test/resources/credentials.properties and add your mobile + OTP.");
      }
      properties.load(in);
    }
    return properties;
  }

  private static String firstNonBlank(String primary, String fallback) {
    if (primary != null && !primary.isBlank()) {
      return primary.trim();
    }
    return fallback == null ? "" : fallback.trim();
  }
}