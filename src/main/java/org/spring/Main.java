package org.spring;

import org.spring.config.Configurations;
import org.spring.service.Services;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.security.Provider;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ApplicationContext context  = new AnnotationConfigApplicationContext(Configurations.class);
        Services service = context.getBean(Services.class);
        System.out.println(service.getData());
        
        }
    }
