package org.example.unit;

import com.microsoft.playwright.Page;
import org.example.browserfactory.BrowserFactoryCreate;
import org.junit.jupiter.api.*;

class SampleTest {

    Page page;

    @BeforeEach
    void setUp() {
        page = BrowserFactoryCreate.getPage();
        page=BrowserFactoryCreate.getBrowserContext().newPage();
        page.setDefaultTimeout(30000);
    }

    @Test
    void testFirstPage() {
        BrowserFactoryCreate.launchBrowser();
        page.navigate("https://practicesoftwaretesting.com/");


        page.locator(".icheck").nth(5).check();


        page.locator(".card-title").nth(1).click();


        page.locator("[data-test='add-to-cart']").click();
    }

    @AfterEach
    void tearDown() {
        BrowserFactoryCreate.closeBrowser();
    }
}
