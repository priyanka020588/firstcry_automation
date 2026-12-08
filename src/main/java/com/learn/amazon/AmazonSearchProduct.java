package com.learn.amazon;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import java.util.ArrayList;

/**
 * Practice script (main only): open Amazon, search Laptop, list first 10 titles.
 */
public class AmazonSearchProduct {

  public static void main(String[] args) {
    try (Playwright playwright = Playwright.create()) {
      Browser browser = playwright.chromium().launch(
          new BrowserType.LaunchOptions().setHeadless(false));
      Page page = browser.newPage();

      page.navigate("https://www.amazon.in/");
      page.locator("#twotabsearchtextbox").fill("Laptop");
      page.locator("#nav-search-submit-button").click();
      page.locator("[data-component-type='s-search-result']").first().waitFor();

      var allTitles = page.locator("[data-component-type='s-search-result'] h2 span");
      ArrayList<String> productNames = new ArrayList<>();

      for (int i = 0; i < 10; i++) {
        if (i >= allTitles.count()) {
          break;
        }
        productNames.add(allTitles.nth(i).innerText());
      }

      System.out.println("Products found: " + productNames.size());
      for (String name : productNames) {
        System.out.println("- " + name);
      }

      if (productNames.isEmpty()) {
        throw new IllegalStateException(
            "No products found. Check for captcha in the browser.");
      }

      browser.close();
    }
  }
}