package com.codeit.hrbank;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.util.Collections;

@SpringBootApplication
@EnableJpaAuditing
public class HrBankApplication {
    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(HrBankApplication.class);

        // Railway에서 넘겨주는 PORT 환경변수 읽기
        String port = System.getenv("PORT");

        if (port != null) {
            app.setDefaultProperties(Collections.singletonMap("server.port", port));
        }

        app.run(args);
    }
}
