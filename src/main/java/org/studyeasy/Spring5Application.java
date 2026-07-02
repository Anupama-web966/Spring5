package org.studyeasy;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.studyeasy.interfaces.Car;

@SpringBootApplication
public class Spring5Application {

    public static void main(String[] args) {
        // Start the Spring Boot application context
        ConfigurableApplicationContext context = SpringApplication.run(Spring5Application.class, args);
        
        // Retrieve the corolla bean
        Car myCar = context.getBean("corolla", Car.class);
        System.out.println("-------------------------------------");
        System.out.println("Output: " + myCar.specs());
        System.out.println("-------------------------------------");
        
        // Close the context
        context.close();
    }
}