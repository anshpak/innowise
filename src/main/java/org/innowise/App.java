package org.innowise;

import org.innowise.config.DatabaseConfig;
import org.innowise.config.LiquibaseConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class App {
    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext()) {
            context.register(DatabaseConfig.class, LiquibaseConfig.class);
            context.scan("org.example.service", "org.example.repository");
            context.refresh();

            System.out.println("Application started successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }


    }
}