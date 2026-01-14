package org.aleena.contestlab;

import jakarta.annotation.PostConstruct;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ContestLabApplication {
    public ContestLabApplication() {
    }

    public static void main(String[] args) {
        SpringApplication.run(ContestLabApplication.class, args);
    }

    @PostConstruct
    public void init() {

    }
}
