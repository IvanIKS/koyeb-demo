package ua.nure.kz.koyebdemo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldController {
    @GetMapping("/")
    public String helloKoyeb() {
        return "Hello Koyeb!" ;
    }
}
