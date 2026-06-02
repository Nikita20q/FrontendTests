package steps;

import io.cucumber.java.ru.Дано;
import io.cucumber.java.ru.И;
import io.cucumber.java.ru.Когда;
import io.cucumber.java.ru.Тогда;
import pages.FramesPage;
import pages.Page;
import pages.PageRegistry;
import pages.TestContext;

public class FramesSteps {

    private FramesPage getFramesPage() {
        return (FramesPage) TestContext.getCurrentPage();
    }
    @И("переключаемся на внешний фрейм")
    public void switchToOuterFrame() {
        getFramesPage().switchToOuterFrame();
    }

    @И("переключаемся на внутренний фрейм")
    public void switchToInnerFrame() {
        getFramesPage().switchToInnerFrame();
    }

    @И("возвращаемся к основному контенту")
    public void switchToDefaultContent() {
        getFramesPage().switchToDefaultContent();
    }

    @Когда("кликаем на кнопку по тексту {string}")
    public void clickButtonByText(String buttonText) {
        getFramesPage().clickButtonByText(buttonText);
    }

    @Когда("кликаем на кнопку по имени {string}")
    public void clickButtonByName(String buttonName) {
        getFramesPage().clickButtonByName(buttonName);
    }

    @Когда("кликаем на кнопку по data-атрибуту {string}")
    public void clickButtonByDataAttribute(String dataValue) {
        getFramesPage().clickButtonByDataAttribute(dataValue);
    }

    @Тогда("результат содержит {string}")
    public void checkResultContains(String expectedText) {
        getFramesPage().checkText("result", expectedText);
    }
}