package com.marcos.estudos.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.marcos.estudos.service.ServiceHello;

@RestController
@RequestMapping("/hello")
public class ControllerHello {
    private ServiceHello service;

    public ControllerHello(ServiceHello service){
        this.service = service;
    }

    @GetMapping
    public String helloRepository(){
        return service.helloRepository();
    }

}
