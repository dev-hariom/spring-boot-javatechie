package com.devhari;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import jakarta.servlet.ServletContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.Arrays;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(title = "course service api",
        description = "api documentation for course service"),
        servers = @Server(url = "https://localhost:8080/", description = "local host url" ))
public class SpringbootJavatechieApplication implements CommandLineRunner{
     void main(String[] args) {
         ConfigurableApplicationContext context = SpringApplication.run(SpringbootJavatechieApplication.class, args);
         String[] beanDefinitionNames = context.getBeanDefinitionNames();
         //Arrays.sort(beanDefinitionNames);

         /*for(String bean : beanDefinitionNames){
             System.out.println(bean);
         }*/
     }

    @Autowired
    private ServletContext servletContext;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=== Registered Servlets in Embedded Tomcat ===");
        servletContext.getServletRegistrations().forEach((name, registration) ->{
            System.out.println("Servlet Name : " + name);
            System.out.println("Class        : " + registration.getClassName());
            System.out.println("URL Mappings : " + registration.getMappings());
            System.out.println("----------------------------------------------");

        });
    }
}
