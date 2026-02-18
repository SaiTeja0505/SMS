package com.example.sms.controller;

import com.example.sms.model.FullTimeStudent;
import com.example.sms.model.PartTimeStudent;
import com.example.sms.model.Student;
import com.example.sms.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;

@Controller
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping({"/", "/students"})
    public String list(Model m) {
        m.addAttribute("students", service.findAll());
        return "list";
    }

    @GetMapping("/students/add/full")
    public String addFullForm(Model m) {
        m.addAttribute("student", new FullTimeStudent());
        return "add_full";
    }

    @GetMapping("/students/add/part")
    public String addPartForm(Model m) {
        m.addAttribute("student", new PartTimeStudent());
        return "add_part";
    }

    @PostMapping("/students/add/full")
    public String addFull(@ModelAttribute FullTimeStudent s) {
        service.save(s);
        return "redirect:/students";
    }

    @PostMapping("/students/add/part")
    public String addPart(@ModelAttribute PartTimeStudent s) {
        service.save(s);
        return "redirect:/students";
    }

    @GetMapping("/students/view/{id}")
    public String view(@PathVariable Integer id, Model m) {
        service.findById(id).ifPresentOrElse(
                student -> m.addAttribute("student", student),
                () -> m.addAttribute("error", "Student not found")
        );
        return "view";
    }

    @PostMapping("/students/delete/{id}")
    public String delete(@PathVariable Integer id) {
        service.delete(id);
        return "redirect:/students";
    }

    @GetMapping("/students/sort/id")
    public String sortById(Model m) {
        var list = service.findAll();
        list.sort(Comparator.comparing(Student::getId));
        m.addAttribute("students", list);
        return "list";
    }

    @GetMapping("/students/sort/firstname")
    public String sortByFirstName(Model m) {
        var list = service.findAll();
        list.sort(Comparator.comparing(Student::getFirstName));
        m.addAttribute("students", list);
        return "list";
    }
}
