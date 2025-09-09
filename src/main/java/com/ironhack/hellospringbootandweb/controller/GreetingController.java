package com.ironhack.hellospringbootandweb.controller;

import com.ironhack.hellospringbootandweb.service.GreetingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// naming: ModelName + Controller

// RestController <- Controller <- Component <- Bean
@RestController
public class GreetingController {

    // @Autowired <- Dependency (field) injection
    private final GreetingService greetingService;

    public GreetingController(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    // http://localhost:8080/hello
    @GetMapping("/hello") // <-- kind of makes this method available to the outside, to a specific "address"
    public String greet(){
        return greetingService.greet();
    }
}
