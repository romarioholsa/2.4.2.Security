package example.dao;


import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import example.model.User;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class UserDaoImpl implements UserDao {

    @PersistenceContext
    private EntityManager em;

    @Override
    public User findByUsername(String username) {
        // Используем JOIN FETCH для загрузки ролей вместе с пользователем
        return em.createQuery(
                        "SELECT u FROM User u JOIN FETCH u.roles WHERE u.username = :name",
                        User.class
                )
                .setParameter("name", username)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<User> getAllUsers() {
        return em.createQuery("SELECT u FROM User u", User.class).getResultList();
    }

    @Override
    public User getUserById(Long id) {
        return em.find(User.class, id);
    }

    @Override
    public void saveUser(User user) {
        em.persist(user);
    }

    @Override
    public void updateUser(User user) {
        em.merge(user);
    }

    @Override
    public void deleteUser(Long id) {
        User user = em.find(User.class, id);
        if (user != null) {
            em.remove(user);
        }
    }
}