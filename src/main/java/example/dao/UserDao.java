package example.dao;

import example.model.User;
import java.util.List;


public interface UserDao {
    User findByUsername(String username);

    List<User> getAllUsers();

    User getUserById(Long id);

    void saveUser(User user);

    void updateUser(User user);

    void deleteUser(Long id);
}