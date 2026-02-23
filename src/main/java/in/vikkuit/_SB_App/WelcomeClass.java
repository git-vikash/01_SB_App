package in.vikkuit._SB_App;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeClass {
    @GetMapping("/")
    public String getMsg(){
        System.out.println("Welcome to Vikku IT.");

        return "Welcome Vikku!";
    }
}
