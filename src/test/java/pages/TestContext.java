package pages;

import org.openqa.selenium.WebDriver;

public class TestContext {
    private static Page currentPage;

    public static void setCurrentPage(Page currentPage) {
        TestContext.currentPage = currentPage;
    }

    public static Page getCurrentPage() {
        return currentPage;
    }
}
