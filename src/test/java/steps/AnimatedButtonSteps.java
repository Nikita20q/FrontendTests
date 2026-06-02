package steps;

import io.cucumber.java.ru.Когда;
import io.cucumber.java.ru.Тогда;
import pages.AnimatedButtonPage;
import pages.TestContext;

public class AnimatedButtonSteps {

    private AnimatedButtonPage getPage() {
        return (AnimatedButtonPage) TestContext.getCurrentPage();
    }

    @Когда("нажимаем кнопку Start Animation")
    public void startAnimation() {
        getPage().startAnimation();
    }

    @Когда("ожидаем завершения анимации")
    public void waitForAnimation() {
        getPage().waitForAnimationToFinish();
    }

    @Когда("кликаем по Moving Target")
    public void clickMovingTarget() {
        getPage().clickMovingTarget();
    }

    @Тогда("анимация завершена")
    public void checkAnimationFinished() {
        getPage().checkAnimationFinished();
    }

    @Тогда("статус содержит {string}")
    public void checkStatusContains(String expectedText) {
        getPage().checkStatusContains(expectedText);
    }

}