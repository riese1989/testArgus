package org.pestov.testargus;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class TestArgusApplication {

    public static void main(String[] args) {
        SpringApplication.run(TestArgusApplication.class, args);
    }

}
