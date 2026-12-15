package com.example.cazzo1.dao;

import com.example.cazzo1.entity.Rubrica;

import java.util.List;

public interface DAORubrica {
    // solo i metodi crud
    Rubrica creaRubrica(Rubrica rubrica);
    Rubrica getRubricaById(int id);
    List<Rubrica> getAllRubriche();
    Rubrica deleteRubrica(int id);

}
