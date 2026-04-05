package org.example;

import org.example.config.AppConfig;
import org.example.model.SystemConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        // Khoi tao Spring Container voi lop cau hinh Java
        AnnotationConfigApplicationContext context = 
            new AnnotationConfigApplicationContext(AppConfig.class);
        
        // Lay Bean SystemConfig tu Container
        SystemConfig config = context.getBean(SystemConfig.class);

        config.displayConfig();

        context.close();
    }
}