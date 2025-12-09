package com.InternetRepublic.LigFiRepublic.Controllers;


import org.springframework.web.bind.annotation.GetMapping;

@org.springframework.stereotype.Controller
public class Passport_checker {
    @GetMapping("/Passport_control")
    public String Passport_control(){
        return "Passport_control";
    }
}
