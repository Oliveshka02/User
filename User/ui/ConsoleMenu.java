package User.ui;


import User.service.UserService;
import java.util.Scanner;

/**
 * Консольное меню для взаимодействия с пользователем
 */
public class ConsoleMenu {
    private final UserService service;
    private final Scanner scanner;
    private boolean running;

    public ConsoleMenu() {
        this.service = new UserService();
        this.scanner = new Scanner(System.in);
        this.running = true;
    }


    public void start() {
        System.out.println("=== СИСТЕМА УПРАВЛЕНИЯ ПОЛЬЗОВАТЕЛЯМИ ===");

        while (running) {
            showMenu();
            int choice = getChoice();
            processChoice(choice);
            System.out.println();
        }
    }


    private void showMenu() {
        System.out.println("Выберите операцию:");
        System.out.println("1. Добавить нового пользователя");
        System.out.println("2. Удалить существующего пользователя");
        System.out.println("3. Проверить существует ли пользователь");
        System.out.println("4. Изменить логин существующего пользователя");
        System.out.println("5. Изменить пароль существующего пользователя");
        System.out.println("0. Выйти из программы");
        System.out.print("Ваш выбор: ");
    }


    private int getChoice() {
        try {
            String input = scanner.nextLine();
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return -1;
        }
    }


    private void processChoice(int choice) {
        switch (choice) {
            case 1 -> addUser();
            case 2 -> removeUser();
            case 3 -> checkUser();
            case 4 -> changeLogin();
            case 5 -> changePassword();
            case 0 -> exit();
            default -> System.out.println("❌ Неверный выбор! Попробуйте ещё раз.");
        }
    }


    private void addUser() {
        try {
            System.out.print("Введите логин: ");
            String login = scanner.nextLine();
            System.out.print("Введите пароль: ");
            String password = scanner.nextLine();
            service.addUser(login, password);
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Ошибка валидации: " + e.getMessage());
        }
    }


    private void removeUser() {
        System.out.print("Введите логин пользователя для удаления: ");
        String login = scanner.nextLine();
        service.removeUser(login);
    }


    private void checkUser() {
        System.out.print("Введите логин для проверки: ");
        String login = scanner.nextLine();
        service.checkUserExists(login);
    }


    private void changeLogin() {
        System.out.print("Введите текущий логин: ");
        String oldLogin = scanner.nextLine();
        System.out.print("Введите новый логин: ");
        String newLogin = scanner.nextLine();
        service.changeLogin(oldLogin, newLogin);
    }


    private void changePassword() {
        try {
            System.out.print("Введите логин пользователя: ");
            String login = scanner.nextLine();
            System.out.print("Введите новый пароль: ");
            String newPassword = scanner.nextLine();
            service.changePassword(login, newPassword);
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Ошибка валидации: " + e.getMessage());
        }
    }


    private void exit() {
        System.out.println("👋 До свидания!");
        running = false;
        scanner.close();
    }
}
