package com.itb.inf2cm.pizzariac.controller;

import com.itb.inf2cm.pizzariac.model.entity.Categoria;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/categoria")
public class CategoriaController {

    List<Categoria> produtos= new ArrayList<Categoria>();


    @GetMapping
    public List<Categoria> findAll(){

        return produtos;
    }
}