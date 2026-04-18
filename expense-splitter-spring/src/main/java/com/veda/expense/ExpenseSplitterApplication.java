package com.veda.expense;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ExpenseSplitterApplication {
    public static void main(String[] args) {
        SpringApplication.run(ExpenseSplitterApplication.class, args);
        System.out.println("\n✅ Expense Splitter is running!");
        System.out.println("🌐 Open: http://localhost:8080/\n");
    }
}
