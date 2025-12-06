package ua.edu.university.bookmanager;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class BookController {
    private static final Logger logger = Logger.getLogger(BookController.class.getName());

    private final BookService model;
    private final BookView view;

    public BookController(BookService model, BookView view) {
        this.model = model;
        this.view = view;
        logger.log(Level.CONFIG, "Контролер ініціалізовано.");
    }

    public void run() {
        logger.log(Level.INFO, "Запуск головного циклу програми.");
        view.printMessage("===== Початковий масив книг =====");
        view.printBooks(model.getAllBooks());

        boolean running = true;
        while (running) {
            view.printMenu();
            int choice = view.getUserChoice();
            logger.log(Level.FINE, "Користувач обрав опцію: {0}", choice);

            switch (choice) {
                case 1:
                    String author = view.getAuthorInput();
                    logger.log(Level.FINE, "Запит автора: {0}", author);
                    view.printBooks(model.getBooksByAuthor(author));
                    break;
                case 2:
                    String publisher = view.getPublisherInput();
                    logger.log(Level.FINE, "Запит видавництва: {0}", publisher);
                    view.printBooks(model.getBooksByPublisher(publisher));
                    break;
                case 3:
                    int year = view.getYearInput();
                    if (year != -1) {
                        logger.log(Level.FINE, "Запит року: {0}", year);
                        view.printBooks(model.getBooksPublishedAfterYear(year));
                    } else {
                        logger.log(Level.WARNING, "Введено некоректний рік.");
                        view.printMessage("Некоректний рік!");
                    }
                    break;
                case 4:
                    view.printMessage("===== Книги, відсортовані за видавництвом =====");
                    view.printBooks(model.sortBooksByPublisher());
                    break;

                case 5: {
                    String filePath = view.getFilePathInput("збереження");
                    model.saveBooksToFile(filePath);
                    break;
                }
                case 6: {
                    String filePath = view.getFilePathInput("завантаження");
                    model.loadBooksFromFile(filePath);
                    view.printMessage("Дані завантажено. Поточний список книг:");
                    view.printBooks(model.getAllBooks());
                    break;
                }

                case 0:
                    running = false;
                    logger.log(Level.INFO, "Користувач обрав вихід. Зупинка циклу.");
                    view.printMessage("Вихід з програми.");
                    break;
                default:
                    logger.log(Level.WARNING, "Введено невірний вибір меню: {0}", choice);
                    view.printMessage("Неправильний вибір! Спробуйте ще раз.");
                    break;
            }
        }
    }
}
