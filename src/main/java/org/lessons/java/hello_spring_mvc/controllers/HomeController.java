package org.lessons.java.hello_spring_mvc.controllers;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/")
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/benvenuto")
    public String benvenuto(@RequestParam String nome, Model model) {
        model.addAttribute("nome", nome);
        return "benvenuto";
    }

    @GetMapping("/finetour")
    public String finetour(@RequestParam String nome, Model model) {
        model.addAttribute("nome", nome);
        model.addAttribute("currentDate", LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        return "finetour";
    }

}
