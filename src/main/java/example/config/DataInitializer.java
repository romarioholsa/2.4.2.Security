package example.config;

import example.model.Role;
import example.model.User;
import example.service.UserService;
import org.springframework.stereotype.Component;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashSet;
import java.util.Set;
import org.springframework.context.event.EventListener;


@Component
public class DataInitializer {

    private final UserService userService;

    @PersistenceContext
    private EntityManager entityManager;

    public DataInitializer(UserService userService) {
        this.userService = userService;
    }

    @EventListener(org.springframework.context.event.ContextRefreshedEvent.class)
    @Transactional
    public void init() {
               // 1. Получаем или создаем роли
        Role adminRole = getOrCreateRole("ROLE_ADMIN");
        Role userRole = getOrCreateRole("ROLE_USER");

        // 2. Создаем админа
        if (userService.findByUsername("admin") == null) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword("{noop}4567");

            Set<Role> roles = new HashSet<>();
            roles.add(adminRole);
            roles.add(userRole);
            admin.setRoles(roles);

            userService.saveUser(admin);
        }

        // 3. Создаем обычного пользователя
        if (userService.findByUsername("user") == null) {
            User user = new User();
            user.setUsername("user");
            user.setPassword("{noop}1234");

            Set<Role> roles = new HashSet<>();
            roles.add(userRole);
            user.setRoles(roles);

            userService.saveUser(user);
        }
    }

    private Role getOrCreateRole(String roleName) {
        try {
            return entityManager.createQuery("SELECT r FROM Role r WHERE r.name = :name", Role.class)
                    .setParameter("name", roleName)
                    .getSingleResult();
        } catch (NoResultException e) {
            Role newRole = new Role(roleName);
            entityManager.persist(newRole); // Теперь транзакция активна и это сработает
            return newRole;
        }
    }
}