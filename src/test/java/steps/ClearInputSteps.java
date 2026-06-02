package steps;

import io.cucumber.java.ru.Когда;
import io.cucumber.java.ru.Тогда;
import pages.ClearInputPage;
import pages.TestContext;

public class ClearInputSteps {

    private ClearInputPage getClearInputPage() {
        return (ClearInputPage) TestContext.getCurrentPage();
    }

    @Когда("очищаем поле {string}")
    public void clearField(String fieldName) {
        getClearInputPage().clearField(fieldName);
    }

    @Когда("очищаем все поля")
    public void clearAllFields() {
        getClearInputPage().clearAllFields();
    }

    @Тогда("все поля очищены")
    public void checkAllFieldsCleared() {
        getClearInputPage().checkAllFieldsCleared();
    }
}