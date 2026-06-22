package com.example.Hogwarts;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class StudentController {
    @GetMapping("/hogwarts")
    public String getStudent() {
        return "Student: Harry Potter, House: Gryffindor";
    }
}
