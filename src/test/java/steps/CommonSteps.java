package steps;

import io.cucumber.java.ru.Дано;
import pages.Page;
import pages.PageRegistry;
import pages.TestContext;

public class CommonSteps {

    @Дано("загружаем страницу {string}")
    public void openPage(String pageName) {
        Page page = PageRegistry.load(pageName);
        TestContext.setCurrentPage(page);
    }
}