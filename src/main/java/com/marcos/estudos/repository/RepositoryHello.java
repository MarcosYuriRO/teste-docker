package com.marcos.estudos.repository;

import org.springframework.stereotype.Repository;

import com.marcos.estudos.model.Hello;

@Repository
public class RepositoryHello {
    public String helloRepository(){
        Hello hello = new Hello("Hello, World!");
        return hello.getMensagem();
    }
}
