package com.example.sprboo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class Controller {

    @Autowired
    Services service;

    @GetMapping("students")
    public List<Students> getStudents() {
        return service.getStudents();
    }

    @GetMapping("students/{rno}")
    public Students getstu(@PathVariable("rno") int rno){
        return service.getstu(rno);
    }

    @PostMapping("students")
    public String addstu(@RequestBody Students student){
        service.addstu(student);
        return "success";

    }
    @PutMapping("students")
    public String updatestu(@RequestBody Students student){
        service.update(student);
        return "success";
    }

    @DeleteMapping("students/{rno}")
    public String deletestu(@PathVariable("rno") int rno){
        service.delete(rno);
        return "Deleted";
    }


}
