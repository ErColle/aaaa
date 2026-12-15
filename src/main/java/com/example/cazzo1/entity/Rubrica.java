package com.example.cazzo1.entity;

import java.util.HashSet;
import java.util.Set;

public class Rubrica {
    private int id;
    private String proprietario;
    private int anno_creazione;
    private Set<Contatto> listaContatti;

    public Rubrica(int id, String proprietario, int anno_creazione) {
        this.id = id;
        this.proprietario = proprietario;
        this.anno_creazione = anno_creazione;
        this.listaContatti = new HashSet<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getProprietario() {
        return proprietario;
    }

    public void setProprietario(String proprietario) {
        this.proprietario = proprietario;
    }

    public int getAnno_creazione() {
        return anno_creazione;
    }

    public void setAnno_creazione(int anno_creazione) {
        this.anno_creazione = anno_creazione;
    }

    public Set<Contatto> getListaContatti() {
        return listaContatti;
    }

    public void setListaContatti(Set<Contatto> listaContatti) {
        this.listaContatti = listaContatti;
    }
}
