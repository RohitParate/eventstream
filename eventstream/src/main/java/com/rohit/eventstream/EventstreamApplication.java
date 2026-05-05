package com.rohit.eventstream;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class EventstreamApplication {

    public static void main(String[] args) {
        SpringApplication.run(EventstreamApplication.class, args);
    }
}
