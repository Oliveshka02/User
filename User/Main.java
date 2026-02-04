package User;

import User.ui.ConsoleMenu;

/**
 * Главный класс приложения
 * Точка входа в программу
 */
public class Main {
    public static void main(String[] args) {
        ConsoleMenu menu = new ConsoleMenu();
        menu.start();
    }
}