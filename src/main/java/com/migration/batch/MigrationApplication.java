package com.migration.batch;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MigrationApplication {
    public static void main(String[] args) {
        SpringApplication.run(MigrationApplication.class, args);
        System.out.println("=========================================================");
        System.out.println("Batch Migration Job completed successfully");
        System.out.println("=========================================================");
    }
}
