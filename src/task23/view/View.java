package task23.view;

import task23.model.Shape;

import java.text.MessageFormat;
import java.util.Locale;
import java.util.ResourceBundle;

public class View {
    private static final String BUNDLE_BASE_NAME = "location.messages";
    private ResourceBundle bundle;

    public View(Locale locale) {
        this.bundle = ResourceBundle.getBundle(BUNDLE_BASE_NAME, locale);
    }

    public void setLocale(Locale locale) {
        this.bundle = ResourceBundle.getBundle(BUNDLE_BASE_NAME, locale);
    }

    public String getMessage(String key) {
        return bundle.getString(key);
    }

    public String getFormattedMessage(String key, Object... args) {
        return MessageFormat.format(bundle.getString(key), args);
    }

    public void printMessage(String message) {
        System.out.println(message);
    }

    public void printInline(String message) {
        System.out.print(message);
    }

    public void printShapes(Shape[] shapes) {
        if (shapes == null || shapes.length == 0) {
            System.out.println(bundle.getString("msg.empty_array"));
            return;
        }
        for (Shape shape : shapes) {
            System.out.println(shape.toString());
        }
        System.out.println("--------------------------------------------------");
    }

    public void showMenu() {
        System.out.println("\n" + bundle.getString("menu.title"));
        System.out.println(bundle.getString("menu.option1"));
        System.out.println(bundle.getString("menu.option2"));
        System.out.println(bundle.getString("menu.option3"));
        System.out.println(bundle.getString("menu.option4"));
        System.out.println(bundle.getString("menu.option5"));
        System.out.println(bundle.getString("menu.option6"));
        System.out.println(bundle.getString("menu.option0"));
        System.out.print(bundle.getString("menu.prompt"));
    }

    public void showLanguageMenu() {
        System.out.println(bundle.getString("lang.menu_title"));
        System.out.println(bundle.getString("lang.uk"));
        System.out.println(bundle.getString("lang.en"));
        System.out.println(bundle.getString("lang.de"));
        System.out.print(bundle.getString("lang.prompt"));
    }
}
