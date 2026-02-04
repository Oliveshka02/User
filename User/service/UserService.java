package User.service;

import User.repository.UserRepository;


public class UserService {
    private final UserRepository repository;

    public UserService() {
        this.repository = new UserRepository();
    }

    /**
     * Добавление нового пользователя с валидацией
     */
    public void addUser(String login, String password) {
        validateInput(login, password);

        if (repository.addUser(login, password)) {
            System.out.println("✅ Пользователь '" + login + "' успешно добавлен!");
        } else {
            System.out.println("❌ Ошибка: пользователь с логином '" + login + "' уже существует!");
        }
    }


    public void removeUser(String login) {
        if (login == null || login.trim().isEmpty()) {
            System.out.println("❌ Логин не может быть пустым!");
            return;
        }

        if (repository.removeUser(login)) {
            System.out.println("✅ Пользователь '" + login + "' удалён!");
        } else {
            System.out.println("❌ Пользователь с логином '" + login + "' не найден!");
        }
    }


    public void checkUserExists(String login) {
        if (repository.userExists(login)) {
            System.out.println("✅ Пользователь '" + login + "' существует в системе.");
        } else {
            System.out.println("❌ Пользователь '" + login + "' не найден.");
        }
    }


    public void changeLogin(String oldLogin, String newLogin) {
        if (oldLogin == null || newLogin == null ||
                oldLogin.trim().isEmpty() || newLogin.trim().isEmpty()) {
            System.out.println("❌ Логины не могут быть пустыми!");
            return;
        }

        if (oldLogin.equals(newLogin)) {
            System.out.println("❌ Новый логин должен отличаться от старого!");
            return;
        }

        if (repository.changeLogin(oldLogin, newLogin)) {
            System.out.println("✅ Логин изменён с '" + oldLogin + "' на '" + newLogin + "'");
        } else {
            if (!repository.userExists(oldLogin)) {
                System.out.println("❌ Пользователь '" + oldLogin + "' не найден!");
            } else {
                System.out.println("❌ Логин '" + newLogin + "' уже занят!");
            }
        }
    }


    public void changePassword(String login, String newPassword) {
        if (login == null || login.trim().isEmpty()) {
            System.out.println("❌ Логин не может быть пустым!");
            return;
        }

        validateInput(login, newPassword);

        if (repository.changePassword(login, newPassword)) {
            System.out.println("✅ Пароль для пользователя '" + login + "' успешно изменён!");
        } else {
            System.out.println("❌ Пользователь '" + login + "' не найден!");
        }
    }


    private void validateInput(String login, String password) {
        if (login == null || password == null ||
                login.trim().isEmpty() || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Логин и пароль не могут быть пустыми!");
        }
        if (login.length() < 3) {
            throw new IllegalArgumentException("Логин должен быть не менее 3 символов!");
        }
        if (password.length() < 4) {
            throw new IllegalArgumentException("Пароль должен быть не менее 4 символов!");
        }
    }


    public void showUserCount() {
        System.out.println("📊 Общее количество пользователей: " + repository.getCount());
    }
}
