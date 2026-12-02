package task23;

import task23.controller.Controller;
import task23.view.View;

import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        View view = new View(Locale.forLanguageTag("uk"));
        Controller controller = new Controller(view);
        controller.run();
    }
}
