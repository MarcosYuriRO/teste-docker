package com.marcos.estudos.service;

import org.springframework.stereotype.Service;

import com.marcos.estudos.repository.RepositoryHello;

@Service
public class ServiceHello {
    private RepositoryHello repository;

    public ServiceHello(RepositoryHello repository){
        this.repository = repository;
    }

    public String helloRepository(){
        String mensagem = repository.helloRepository();

        if (mensagem.contains("Hello")) {
            return mensagem;
        } else {
            return "Mensagem inválida! Deve conter 'Hello'.";
        }
    }

}
