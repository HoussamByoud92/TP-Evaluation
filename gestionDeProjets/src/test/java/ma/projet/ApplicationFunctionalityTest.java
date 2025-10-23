package ma.projet;

import ma.projet.classes.Employe;
import ma.projet.classes.Projet;
import ma.projet.service.EmployeService;
import ma.projet.service.ProjetService;
import ma.projet.util.HibernateConfig;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class ApplicationFunctionalityTest {

    @Test
    public void testBasicDatabaseOperations() {
        System.out.println("[DEBUG_LOG] Starting basic database operations test");
        
        try (AnnotationConfigApplicationContext context = 
                new AnnotationConfigApplicationContext(HibernateConfig.class)) {
            
            System.out.println("[DEBUG_LOG] Context initialized");
            
            // Get services
            EmployeService employeService = context.getBean(EmployeService.class);
            ProjetService projetService = context.getBean(ProjetService.class);
            
            // Create and save an employee
            Employe employe = new Employe("Test", "User", "test.user@example.com", "0123456789");
            employeService.create(employe);
            System.out.println("[DEBUG_LOG] Employee created with ID: " + employe.getId());
            
            // Verify employee was saved
            Employe savedEmploye = employeService.findById(employe.getId());
            assertNotNull(savedEmploye, "Saved employee should not be null");
            assertEquals("Test", savedEmploye.getNom(), "Employee name should match");
            
            // Create and save a project
            Projet projet = new Projet("Test Project", 
                    LocalDate.now(), 
                    LocalDate.now().plusMonths(3), 
                    10000.0, 
                    employe);
            projetService.create(projet);
            System.out.println("[DEBUG_LOG] Project created with ID: " + projet.getId());
            
            // Verify project was saved
            Projet savedProjet = projetService.findById(projet.getId());
            assertNotNull(savedProjet, "Saved project should not be null");
            assertEquals("Test Project", savedProjet.getNom(), "Project name should match");
            
            // Verify relationship
            List<Projet> projets = employeService.getProjetsGeresByEmploye(employe.getId());
            assertEquals(1, projets.size(), "Employee should have one project");
            assertEquals("Test Project", projets.get(0).getNom(), "Project name should match");
            
            System.out.println("[DEBUG_LOG] Basic database operations test passed");
        } catch (Exception e) {
            System.err.println("[DEBUG_LOG] Error during test: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
}