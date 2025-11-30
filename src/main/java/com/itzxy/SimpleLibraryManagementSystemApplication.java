package com.itzxy;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;

@ServletComponentScan
@SpringBootApplication
public class SimpleLibraryManagementSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(SimpleLibraryManagementSystemApplication.class, args);
    }

}
