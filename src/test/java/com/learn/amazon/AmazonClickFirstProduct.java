package com.learn.amazon;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AmazonClickFirstProduct {

  @Test
  public void searchAndOpenFirstProduct() {
    runClickFirstProductFlow();
  }

  /** Use Debug above this method (not plain "Debug Java" on files without main). */
  public static void main(String[] args) {
    runClickFirstProductFlow();
  }

  static void runClickFirstProductFlow() {
    try (Playwright playwright = Playwright.create()) {
      Browser browser = playwright.chromium().launch(
          new BrowserType.LaunchOptions().setHeadless(false));
      Page page = browser.newPage();

      page.navigate("https://www.amazon.in/");
      page.locator("#twotabsearchtextbox").fill("Laptop");
      page.locator("#nav-search-submit-button").click();

      var firstProductLink = page.locator(
          "[data-component-type='s-search-result'] h2 a").first();
      firstProductLink.waitFor();
      String searchResultTitle = firstProductLink.innerText();
      firstProductLink.click();

      Assert.assertTrue(page.url().contains("/dp/"),
          "Expected a product page URL with /dp/, got: " + page.url());
      Assert.assertFalse(page.title().isBlank(),
          "Product page title should not be empty");

      System.out.println("Search result clicked: " + searchResultTitle);
      System.out.println("Product page title: " + page.title());

      browser.close();
    }
  }
}