package task23.controller;

import task23.model.*;
import task23.service.FileService;
import task23.view.View;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;
import java.util.logging.*;

public class Controller {
    private static final Logger LOGGER = Logger.getLogger(Controller.class.getName());

    private Shape[] shapes;
    private final View view;
    private final FileService fileService;
    private FileHandler fileHandler;

    public Controller(View view) {
        this.view = view;
        this.fileService = new FileService();
        configureLogging();
        this.shapes = generateShapes(6);
    }

    private void configureLogging() {
        LOGGER.setUseParentHandlers(false);
        LOGGER.setLevel(Level.FINE);

        ConsoleHandler consoleHandler = new ConsoleHandler();
        consoleHandler.setLevel(Level.WARNING);
        consoleHandler.setFormatter(new SimpleFormatter());
        LOGGER.addHandler(consoleHandler);

        try {
            fileHandler = new FileHandler("shapes_app.log", false);
            fileHandler.setEncoding(StandardCharsets.UTF_8.name());
            fileHandler.setLevel(Level.INFO);
            fileHandler.setFormatter(new SimpleFormatter());
            LOGGER.addHandler(fileHandler);
        } catch (IOException e) {
            System.err.println("Не вдалося ініціалізувати файловий лог: " + e.getMessage());
        }
    }

    private Shape[] generateShapes(int size) {
        LOGGER.fine("Детальне трасування (FINE): генерація " + size + " фігур.");
        LOGGER.finest("Трасування (FINEST): відкидається реєстратором рівня FINE.");

        Shape[] generatedShapes = new Shape[size];
        String[] colorKeys = {
            "color.red", "color.blue", "color.green",
            "color.yellow", "color.black", "color.white"
        };
        Random random = new Random();

        for (int i = 0; i < size; i++) {
            String color = view.getMessage(colorKeys[random.nextInt(colorKeys.length)]);
            int type = random.nextInt(3);
            switch (type) {
                case 0 -> generatedShapes[i] = new Rectangle(color, random.nextDouble() * 10 + 2, random.nextDouble() * 10 + 2);
                case 1 -> generatedShapes[i] = new Circle(color, random.nextDouble() * 10 + 2);
                case 2 -> generatedShapes[i] = new Triangle(color, random.nextDouble() * 10 + 2, random.nextDouble() * 10 + 2);
            }
        }
        LOGGER.info("Згенеровано новий масив фігур розміром " + size + ".");
        return generatedShapes;
    }

    public void run() {
        LOGGER.info("Запуск головного циклу програми.");
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
        boolean running = true;

        while (running) {
            view.showMenu();
            if (!scanner.hasNextLine()) {
                break;
            }
            String choice = scanner.nextLine().trim();
            LOGGER.fine("Користувач обрав пункт меню: " + choice);

            try {
                switch (choice) {
                    case "1" -> {
                        shapes = generateShapes(6);
                        view.printMessage(view.getMessage("msg.generated"));
                    }
                    case "2" -> displayStats();
                    case "3" -> {
                        view.printInline(view.getMessage("msg.enter_color"));
                        String searchColor = scanner.nextLine().trim();
                        searchByColor(searchColor);
                    }
                    case "4" -> {
                        view.printInline(view.getMessage("msg.enter_save_path"));
                        String savePath = scanner.nextLine().trim();
                        fileService.saveShapes(shapes, savePath);
                        LOGGER.info("Масив фігур збережено у файл: " + savePath);
                        view.printMessage(view.getMessage("msg.saved"));
                    }
                    case "5" -> {
                        view.printInline(view.getMessage("msg.enter_load_path"));
                        String loadPath = scanner.nextLine().trim();
                        shapes = fileService.loadShapes(loadPath);
                        LOGGER.info("Масив фігур завантажено з файлу: " + loadPath);
                        view.printMessage(view.getMessage("msg.loaded"));
                    }
                    case "6" -> changeLanguage(scanner);
                    case "0" -> {
                        LOGGER.info("Завершення роботи програми користувачем.");
                        running = false;
                    }
                    default -> {
                        LOGGER.warning("Невірний пункт меню: '" + choice + "'");
                        view.printMessage(view.getMessage("msg.invalid_choice"));
                    }
                }
            } catch (IOException e) {
                LOGGER.severe("Помилка вводу-виводу при роботі з файлом: " + e.getMessage());
                view.printMessage(view.getFormattedMessage("msg.file_error", e.getMessage()));
            } catch (ClassNotFoundException e) {
                LOGGER.severe("Помилка десеріалізації класу: " + e.getMessage());
                view.printMessage(view.getFormattedMessage("msg.class_error", e.getMessage()));
            }
        }

        if (fileHandler != null) {
            fileHandler.close();
        }
    }

    private void changeLanguage(Scanner scanner) {
        view.showLanguageMenu();
        if (!scanner.hasNextLine()) {
            return;
        }
        String langChoice = scanner.nextLine().trim();
        Locale newLocale = switch (langChoice) {
            case "1" -> Locale.forLanguageTag("uk");
            case "2" -> Locale.ENGLISH;
            case "3" -> Locale.GERMAN;
            default -> null;
        };

        if (newLocale != null) {
            view.setLocale(newLocale);
            LOGGER.info("Змінено мову інтерфейсу на: " + newLocale.getLanguage());
            view.printMessage(view.getMessage("lang.changed"));
        } else {
            LOGGER.warning("Спроба вибору непідтримуваної мови: '" + langChoice + "'");
            view.printMessage(view.getMessage("lang.invalid"));
        }
    }

    private void searchByColor(String color) {
        LOGGER.info("Виконано пошук фігур за кольором: " + color);
        boolean found = false;
        for (Shape s : shapes) {
            if (s.getShapeColor().equalsIgnoreCase(color)) {
                view.printMessage(s.toString());
                found = true;
            }
        }
        if (!found) {
            LOGGER.warning("Пошук за кольором '" + color + "' не дав результатів.");
            view.printMessage(view.getFormattedMessage("msg.not_found", color));
        }
    }

    private void displayStats() {
        LOGGER.info("Відображення та сортування фігур за площею.");
        view.printMessage(view.getMessage("msg.initial_array"));
        view.printShapes(shapes);

        Arrays.sort(shapes, new AreaComparator());
        view.printMessage(view.getMessage("msg.sorted_area"));
        view.printShapes(shapes);
    }
}
