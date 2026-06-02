package steps;

import io.cucumber.java.ru.Когда;
import io.cucumber.java.ru.Тогда;
import pages.TestContext;
import pages.TextInputPage;

public class TextInputSteps {

    private TextInputPage getTextInputPage() {
        return (TextInputPage) TestContext.getCurrentPage();
    }

    @Когда("вводим текст {string} в поле {string}")
    public void enterText(String value, String fieldName) {
        getTextInputPage().fillField(fieldName, value);
    }

    @Когда("кликаем на кнопку {string}")
    public void clickButton(String buttonName) {
        getTextInputPage().clickButton(buttonName);
    }

    @Тогда("текст кнопки {string} равен {string}")
    public void checkButtonText(String buttonName, String expectedText) {
        getTextInputPage().checkText(buttonName, expectedText);
    }
}