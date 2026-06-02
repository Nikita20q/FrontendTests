package pages;

import org.openqa.selenium.By;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.switchTo;

public class FramesPage extends BasePage implements Page {

    private static final By OUTER_FRAME = By.cssSelector("iframe#frame-outer");
    private static final By INNER_FRAME = By.cssSelector("iframe#frame-inner");

    public void switchToOuterFrame() {
        $(OUTER_FRAME).shouldBe(visible);
        switchTo().frame("frame-outer");
    }

    public void switchToInnerFrame() {
        $(INNER_FRAME).shouldBe(visible);
        switchTo().frame("frame-inner");
    }

    public void switchToDefaultContent() {
        switchTo().defaultContent();
    }

    public void clickButtonByText(String buttonText) {
        By locator = By.xpath(String.format("//button[text()='%s']", buttonText));
        $(locator).shouldBe(visible).click();
    }

    public void clickButtonByName(String buttonName) {
        By locator = By.name(buttonName);
        $(locator).shouldBe(visible).click();
    }

    public void clickButtonByDataAttribute(String dataValue) {
        By locator = By.cssSelector(String.format("button[data-action='%s']", dataValue));
        $(locator).shouldBe(visible).click();
    }

    public void clickButtonByClass(String className) {
        By locator = By.xpath(String.format("//button[contains(@class, '%s')]", className));
        $(locator).shouldBe(visible).click();
    }

    public String getResultText() {
        return $("#result").shouldBe(visible).getText();
    }

    @Override
    public void fillField(String fieldName, String value) {
        throw new UnsupportedOperationException("На странице Frames нет полей для ввода");
    }

    @Override
    public void clickButton(String buttonName) {
        clickButtonByText(buttonName);
    }
    @Override
    public void checkText(String fieldName, String value) {
        String actualText = getResultText();
        if (!actualText.contains(value)) {
            throw new AssertionError(
                    String.format("Ожидался текст '%s', но получено '%s'", value, actualText)
            );
        }
    }

    @Override
    public void checkTextByAttributeValue(String fieldName, String value) {
        throw new UnsupportedOperationException("checkTextByAttributeValue не поддерживается для Frames");
    }

    @Override
    public void selectDropdown(String fieldName, String value) {
        throw new UnsupportedOperationException("На странице Frames нет dropdown");
    }
}