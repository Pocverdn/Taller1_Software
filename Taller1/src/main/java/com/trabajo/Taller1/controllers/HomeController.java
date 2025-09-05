package com.trabajo.Taller1.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class HomeController {
    
    @GetMapping("/")
    public String index(Model model){
        model.addAttribute("title", "Taller 1 -- Santiago Sanchez Carvajal");
        model.addAttribute("suplica", "Pongame 5 porfavor :D");
        return "home/index";
    }

}
