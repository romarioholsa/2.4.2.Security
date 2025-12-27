package example.config;

import example.security.SecurityConfig;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class AppInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {

    // Метод, указывающий на корневой контекст (БД, Security, Service)
    @Override
    protected Class<?>[] getRootConfigClasses() {
        return new Class<?>[]{
                // Здесь должны быть DBConfig.class и ТВОЙ SecurityConfig.class
                SecurityConfig.class,
                HibernateConfig.class
        };
    }

    // Добавляем конфигурацию Web (контроллеры, шаблонизатор)
    @Override
    protected Class<?>[] getServletConfigClasses() {
        return new Class<?>[]{
                WebConfig.class
        };
    }

    // Настройка пути, на который будет откликаться DispatcherServlet
    @Override
    protected String[] getServletMappings() {
        return new String[]{"/"};
    }
}
