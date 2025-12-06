package ua.edu.university.bookmanager;

import java.util.List;
import java.util.Scanner;

public class BookView {
    private final Scanner scanner = new Scanner(System.in);

    public void printMenu() {
        System.out.println("\n===== МЕНЮ =====");
        System.out.println("1. Отримати список книг зазначеного автора");
        System.out.println("2. Отримати список книг зазначеного видавництва");
        System.out.println("3. Отримати список книг, виданих після вказаного року");
        System.out.println("4. Відсортувати та вивести книги за видавництвом");
        System.out.println("5. Зберегти поточний список книг у файл");
        System.out.println("6. Завантажити список книг з файлу");
        System.out.println("0. Вийти з програми");
        System.out.print("Ваш вибір: ");
    }

    public int getUserChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public String getAuthorInput() {
        System.out.print("Введіть автора: ");
        return scanner.nextLine();
    }

    public String getPublisherInput() {
        System.out.print("Введіть видавництво: ");
        return scanner.nextLine();
    }

    public int getYearInput() {
        System.out.print("Введіть рік: ");
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public String getFilePathInput(String action) {
        System.out.print("Введіть ім'я файлу для " + action + " (напр. 'books.dat'): ");
        return scanner.nextLine();
    }

    public void printBooks(List<Book> books) {
        if (books == null || books.isEmpty()) {
            System.out.println("Книг за вашим запитом не знайдено.");
            return;
        }
        System.out.println("--- Список книг (" + books.size() + " шт.) ---");
        for (Book book : books) {
            System.out.println(book);
        }
    }

    public void printMessage(String message) {
        System.out.println(message);
    }
}
