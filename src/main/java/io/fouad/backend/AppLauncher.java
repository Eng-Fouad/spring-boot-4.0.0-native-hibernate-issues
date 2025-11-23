package io.fouad.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ImportRuntimeHints;

@SpringBootApplication
@ImportRuntimeHints(NativeRuntimeHints.class)
public class AppLauncher {
    public static void main(String[] args) {
        var app = new SpringApplication(AppLauncher.class);
        app.run(args);
    }
}