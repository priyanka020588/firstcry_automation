package com.learn.amazon;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;

/**
 * Beginner flow: open Amazon, search Laptop, list first 10 titles.
 */
public class AmazonSearchProduct {

  @Test
  public void searchLaptopAndListFirstTenProducts() {
    runSearchFlow();
  }

  public static void main(String[] args) {
    runSearchFlow();
  }

  static void runSearchFlow() {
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

      Assert.assertFalse(productNames.isEmpty(),
          "No products found. Check for captcha in the browser.");

      browser.close();
    }
  }
}