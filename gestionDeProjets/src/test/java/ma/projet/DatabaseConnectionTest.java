package ma.projet;

import ma.projet.util.HibernateConfig;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class DatabaseConnectionTest {

    @Test
    public void testDatabaseConnection() {
        System.out.println("[DEBUG_LOG] Starting database connection test");
        
        try (AnnotationConfigApplicationContext context = 
                new AnnotationConfigApplicationContext(HibernateConfig.class)) {
            
            System.out.println("[DEBUG_LOG] Context initialized");
            
            // Get the session factory bean
            SessionFactory sessionFactory = context.getBean(SessionFactory.class);
            
            // If we get here without exception, the connection is successful
            assertNotNull(sessionFactory, "SessionFactory should not be null");
            
            System.out.println("[DEBUG_LOG] SessionFactory successfully created");
            System.out.println("[DEBUG_LOG] Database connection test passed");
        } catch (Exception e) {
            System.err.println("[DEBUG_LOG] Error during test: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
}