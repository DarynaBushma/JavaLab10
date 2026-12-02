package task1;

import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class StringReflectionApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);

        String literalString = "Java Reflection Original";
        String anotherPoolRef = "Java Reflection Original";
        String literalReplacement = "Hacked Literal Value!";

        System.out.println("=== Спосіб 1: Строковий літерал ===");
        System.out.println("До зміни:    \"" + literalString + "\"");
        modifyStringViaReflection(literalString, literalReplacement);
        System.out.println("Після зміни: \"" + literalString + "\"");
        System.out.println("Інше посилання на той самий літерал із String Pool: \"" + anotherPoolRef + "\"");

        System.out.println("\n=== Спосіб 2: Введення з клавіатури ===");
        System.out.print("Введіть початковий рядок: ");
        String inputString = scanner.nextLine();

        System.out.print("Введіть рядок для заміни: ");
        String replacement = scanner.nextLine();

        System.out.println("До зміни:    \"" + inputString + "\"");
        modifyStringViaReflection(inputString, replacement);
        System.out.println("Після зміни: \"" + inputString + "\"");
    }

    private static void modifyStringViaReflection(String target, String newValue) {
        try {
            Field valueField = String.class.getDeclaredField("value");
            valueField.setAccessible(true);

            if (valueField.getType() == char[].class) {
                valueField.set(target, newValue.toCharArray());
            } else {
                Field coderField = String.class.getDeclaredField("coder");
                coderField.setAccessible(true);

                byte newCoder = (byte) coderField.get(newValue);
                byte[] newBytes = (byte[]) valueField.get(newValue);

                valueField.set(target, newBytes.clone());
                coderField.set(target, newCoder);

                Field hashField = String.class.getDeclaredField("hash");
                hashField.setAccessible(true);
                hashField.setInt(target, 0);
            }
        } catch (NoSuchFieldException | IllegalAccessException e) {
            System.err.println("Помилка рефлексії: " + e.getMessage());
            System.err.println("Для JDK 9+ додайте JVM-опцію: --add-opens java.base/java.lang=ALL-UNNAMED");
        }
    }
}
