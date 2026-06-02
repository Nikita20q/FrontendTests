package pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;

import java.util.Map;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.$;

public class ClearInputPage extends BasePage implements Page {

    private static final By STATUS_LABEL = By.id("opstatus");

    private final Map<String, By> fields = Map.of(
            "TextInput", By.id("clearInput"),
            "Textarea", By.id("clearTextarea"),
            "Password", By.id("clearPassword"),
            "Email", By.id("clearEmail"),
            "Number", By.id("clearNumber"),
            "Search", By.id("clearSearch"),
            "Url", By.id("clearUrl"),
            "Tel", By.id("clearTel"),
            "ContentEditable", By.id("clearContentEditable")
    );

    public void clearField(String fieldName) {
        By locator = fields.get(fieldName);
        clearElement($(locator));
    }

    public void clearAllFields() {
        fields.keySet().forEach(this::clearField);
    }

    private void clearElement(SelenideElement element) {
        SelenideElement el = element.shouldBe(visible);
        el.click();

        Actions actions = new Actions(WebDriverRunner.getWebDriver());
        actions
                .keyDown(Keys.CONTROL)
                .sendKeys("a")
                .keyUp(Keys.CONTROL)
                .perform();

        el.sendKeys(Keys.BACK_SPACE);
    }

    public void checkAllFieldsCleared() {
        $(STATUS_LABEL).shouldBe(visible).shouldHave(Condition.text("All fields are cleared!"));
    }

    @Override
    public void fillField(String fieldName, String value) {
        throw new UnsupportedOperationException("Не поддерживается");
    }

    @Override
    public void clickButton(String buttonName) {
        throw new UnsupportedOperationException("Не поддерживается");
    }

    @Override
    public void checkText(String fieldName, String value) {
        checkAllFieldsCleared();
    }

    @Override
    public void checkTextByAttributeValue(String fieldName, String value) {
        throw new UnsupportedOperationException("Не поддерживается");
    }

    @Override
    public void selectDropdown(String fieldName, String value) {
        throw new UnsupportedOperationException("Не поддерживается");
    }
}