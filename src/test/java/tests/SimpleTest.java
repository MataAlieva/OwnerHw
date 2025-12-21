package tests;

import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.open;

public class SimpleTest extends TestBase {
    @Test
    void successfulTest () {
        open("https://www.google.com/");
    }
}
