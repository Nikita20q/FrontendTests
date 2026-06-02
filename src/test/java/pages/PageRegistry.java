package pages;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import com.codeborne.selenide.Selenide;

import static com.codeborne.selenide.Selenide.open;

public class PageRegistry {
    private static final Map<String, String> routes = Map.of(
            "SampleApp", "http://www.uitestingplayground.com/sampleapp",
            "Frames", "http://www.uitestingplayground.com/frames",
            "TextInput", "http://www.uitestingplayground.com/textinput",
            "ClearInput", "http://www.uitestingplayground.com/clearinput",
            "AnimatedButton", "http://www.uitestingplayground.com/animation"
    );

    private static final Map<String, Supplier<Page>> pages = Map.of(
            "SampleApp", SampleAppPage::new,
            "Frames", FramesPage::new,
            "TextInput", TextInputPage::new,
            "ClearInput", ClearInputPage::new,
            "AnimatedButton", AnimatedButtonPage::new
    );

    public static Page load(String pageName) {
        System.out.println("Открытие страницы: " + routes.get(pageName));
        open(routes.get(pageName));

        return pages.get(pageName).get();
    }
}
