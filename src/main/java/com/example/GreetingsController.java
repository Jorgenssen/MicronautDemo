package com.example;

import io.micronaut.core.annotation.Nullable;
import io.micronaut.http.MediaType;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;

@Controller("/greetings")
public class GreetingsController {
    @Get(value = "{?name}", processes = MediaType.TEXT_PLAIN)
    String greetings(@Nullable String name) {
        return name == null || name.isBlank()
                ? "Hello, World!\n"
                : String.format("Hello, %s!\n", name);
    }
}
