package no.fint;

import lombok.extern.slf4j.Slf4j;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@Slf4j
@EnableScheduling
@SpringBootApplication
public class Application {

    @Value("${springfox.version}")
    private String version;

    @PostConstruct
    public void init() {
        log.info("Starting version: {}", version);
    }

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

}
