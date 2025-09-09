package com.ironhack.hellospringbootandweb.service;

// naming: ModelName + Service

import com.ironhack.hellospringbootandweb.model.Greeting;
import org.springframework.stereotype.Service;

// Service <- Component <- Bean (an object SpringBoot creates, manages and injects)
// All of them allow the class to be in the SpringBoot CONTEXT, so I can use it
@Service //<-- it allows this class to be injected ("used in spB app")
public class GreetingService {

    public String greet() {
        Greeting greeting = new Greeting("Hello world!!");
        return greeting.getMessage();
    }
}
