package pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import java.util.Map;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class TextInputPage extends BasePage implements Page {
    private final Map<String, By> fields = Map.of(
            "TextField", By.id("newButtonName")
    );

    private final Map<String, By> buttons = Map.of(
            "pressButton", By.id("updatingButton")
    );

    @Override
    public void fillField(String fieldName, String value) {
        By locator = fields.get(fieldName);
        if (locator == null) {
            throw new IllegalArgumentException("Неизвестное поле: " + fieldName);
        }

        SelenideElement input = $(locator).shouldBe(visible);
        input.click();
        input.clear();
        input.sendKeys(value);

        input.sendKeys("\t");
    }

    @Override
    public void clickButton(String buttonName) {
        By locator = buttons.get(buttonName);
        click(locator);
    }

    @Override
    public void checkText(String fieldName, String value) {
        By locator = buttons.get(fieldName);
        $(locator).shouldBe(visible).shouldHave(text(value));
    }


    @Override
    public void checkTextByAttributeValue(String fieldName, String value) {
        By locator = fields.get(fieldName);
        shouldHaveTextByAttributeValue(locator, value);
    }

    @Override
    public void selectDropdown(String fieldName, String value) {
        By locator = fields.get(fieldName);
        select(locator, value);
    }
}
