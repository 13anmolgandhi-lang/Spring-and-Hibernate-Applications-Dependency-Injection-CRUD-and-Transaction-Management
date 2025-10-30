package com.example.di;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainDI {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
        MessageController controller = ctx.getBean(MessageController.class);
        controller.processMessage("Hello from Spring DI!");
        ctx.close();
    }
}
