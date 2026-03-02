package com.aig.tramite_backend.controller;

import com.aig.tramite_backend.entity.Usuario;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping ("v1/auth")
public class AuthController {
    @GetMapping ("hello-world")
    public String HelloWorld(){
//        Usuario.
        return "Hello world";
    }
}
