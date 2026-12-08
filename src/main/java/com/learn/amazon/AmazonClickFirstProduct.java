package com.learn.amazon;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

/**
 * Practice script (main only): search Laptop → click first product → check PDP.
 */
public class AmazonClickFirstProduct {

  public static void main(String[] args) {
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

      if (!page.url().contains("/dp/")) {
        throw new IllegalStateException(
            "Expected a product page URL with /dp/, got: " + page.url());
      }
      if (page.title().isBlank()) {
        throw new IllegalStateException("Product page title should not be empty");
      }

      System.out.println("Search result clicked: " + searchResultTitle);
      System.out.println("Product page title: " + page.title());

      browser.close();
    }
  }
}