package br.com.arthur.rest_whit_spring_boot_and_java_arthur.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.arthur.rest_whit_spring_boot_and_java_arthur.model.Greeting;

import java.util.concurrent.atomic.AtomicLong;

@RestController
public class GreetingController {
   
     private static final String template = "Hello, %s!";
     private final AtomicLong counter = new AtomicLong();

    @RequestMapping("/greeting")
    public Greeting greeting(

        @RequestParam(value = "name", defaultValue = "Hello Wolrd")
        String name){
       return new Greeting(counter.incrementAndGet(), String.format(template, name));
    }
}
