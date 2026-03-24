package com.ram.springsecuritydemo.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {
    @GetMapping("/")
    public String index(){
        return "redirect:/login";
    }

    @GetMapping("/admin")
    public String adminPage(Authentication auth, Model model){
        model.addAttribute("usuario", auth.getName());
        return "admin";
    }

    @GetMapping("/client")
    public String clientPage(Authentication auth, Model model){
        model.addAttribute("usuario", auth.getName());
        return "client";
    }
}
