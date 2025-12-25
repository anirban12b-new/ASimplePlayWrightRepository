package org.example.browserfactory;

import com.microsoft.playwright.*;

import java.util.Locale;

public class BrowserFactoryCreate {
    private static Playwright playwright;
    private static Browser browser;

    public static Browser getBrowser() {
        if (browser == null) {
            playwright = Playwright.create();
            browser = playwright.chromium().launch();
        }
        return browser;
    }

    public static BrowserContext getBrowserContext() {
        return getBrowser().newContext();
    }

    public static Page getPage() {
        return getBrowserContext().newPage();
    }


public static void launchBrowser () {
        BrowserType.LaunchOptions options = new BrowserType.LaunchOptions();
        if(Boolean.parseBoolean(browser.browserType().name().toLowerCase(Locale.of("firefox"))))
            browser = playwright.firefox().launch(options);
       else if(Boolean.parseBoolean(browser.browserType().name().toLowerCase(Locale.of("webkit"))))
            browser = playwright.webkit().launch(options);
       else {
            browser = playwright.chromium().launch(options);
        }
    }

    public static void closeBrowser() {
        if (playwright != null) {
            playwright.close();
            playwright = null;
            browser = null;
        }
    }
}
