package com.InternetRepublic.LigFiRepublic.Controllers;


import com.InternetRepublic.LigFiRepublic.Services.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Passport_API {
    @Autowired
    private Service serv;
    @GetMapping

}
