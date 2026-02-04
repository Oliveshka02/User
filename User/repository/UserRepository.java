package User.repository;


import java.util.HashMap;
import java.util.Map;

public class UserRepository {
    // HashMap: ключ - логин, значение - пароль
    private final Map<String, String> users = new HashMap<>();


    public boolean addUser(String login, String password) {
        if (users.containsKey(login)) {
            return false;
        }
        users.put(login, password);
        return true;
    }


    public boolean removeUser(String login) {
        return users.remove(login) != null;
    }


    public boolean userExists(String login) {
        return users.containsKey(login);
    }


    public String getPassword(String login) {
        return users.get(login);
    }


    public boolean changeLogin(String oldLogin, String newLogin) {
        if (!users.containsKey(oldLogin) || users.containsKey(newLogin)) {
            return false; // Старый не существует или новый уже занят
        }
        String password = users.remove(oldLogin);
        users.put(newLogin, password);
        return true;
    }


    public boolean changePassword(String login, String newPassword) {
        if (!users.containsKey(login)) {
            return false;
        }
        users.put(login, newPassword);
        return true;
    }


    public int getCount() {
        return users.size();
    }


    public Map<String, String> getAllUsers() {
        return new HashMap<>(users);
    }
}
