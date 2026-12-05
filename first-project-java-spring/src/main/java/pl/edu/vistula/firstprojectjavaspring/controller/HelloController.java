package pl.edu.vistula.firstprojectjavaspring.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

// Step 1 of the task used @RestController (= @Controller + @ResponseBody on every method).
// Now we use plain @Controller so that a returned String can be a VIEW NAME (MVC).
@Controller
//@RestController
public class HelloController {

    // @ResponseBody: the returned String is written directly into the HTTP response body
    // instead of being treated as the name of a Thymeleaf template.
    @GetMapping(value = "/")
    @ResponseBody
    public String hello() {
        return "Hello Vistula, in my first Spring controller.";
    }

    // No @ResponseBody: "greeting" is resolved to templates/greeting.html by Thymeleaf.
    // Try: http://localhost:8080/greeting?name=Vistula
    @GetMapping("/greeting")
    public String greeting(@RequestParam(name = "name", required = false, defaultValue = "World") String name,
                           Model model) {
        model.addAttribute("name", name);
        return "greeting";
    }

}
