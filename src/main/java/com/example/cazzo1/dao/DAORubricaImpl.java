package com.example.cazzo1.dao;

import com.example.cazzo1.entity.Rubrica;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class DAORubricaImpl implements DAORubrica{
    Map<Integer, Rubrica> mappa = new HashMap<Integer, Rubrica>();

    @Override
    public Rubrica creaRubrica(Rubrica rubrica) {
        return mappa.put(rubrica.getId(), rubrica);
    }

    @Override
    public Rubrica getRubricaById(int id) {
        return mappa.get(id);
    }

    @Override
    public List<Rubrica> getAllRubriche() {
        return mappa.values().stream().toList();
    }

    @Override
    public Rubrica deleteRubrica(int id) {
        return mappa.remove(id);
    }
}
