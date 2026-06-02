package pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class AnimatedButtonPage extends BasePage implements Page {

    private static final By ANIMATION_BUTTON = By.id("animationButton");
    private static final By MOVING_TARGET = By.id("movingTarget");
    private static final By STATUS_LABEL = By.id("opstatus");

    public void startAnimation() {
        $(ANIMATION_BUTTON).shouldBe(visible).click();
    }

    public void waitForAnimationToFinish() {
        SelenideElement target = $(MOVING_TARGET);
        target.shouldNotHave(Condition.cssClass("spin"), Duration.ofSeconds(10));
    }

    public void clickMovingTarget() {
        $(MOVING_TARGET).shouldBe(visible).click();
    }

    public String getStatusText() {
        return $(STATUS_LABEL).shouldBe(visible).getText();
    }

    public void checkAnimationFinished() {
        String status = getStatusText();
    }

    public void checkStatusContains(String expectedText) {
        $(STATUS_LABEL).shouldBe(visible).shouldHave(Condition.text(expectedText));
    }

    @Override
    public void fillField(String fieldName, String value) {
        throw new UnsupportedOperationException("Не поддерживается");
    }

    @Override
    public void clickButton(String buttonName) {
        if ("StartAnimation".equalsIgnoreCase(buttonName)) {
            startAnimation();
        } else if ("MovingTarget".equalsIgnoreCase(buttonName)) {
            clickMovingTarget();
        }
    }

    @Override
    public void checkText(String fieldName, String value) {
        checkStatusContains(value);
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