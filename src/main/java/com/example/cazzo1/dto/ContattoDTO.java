package com.example.cazzo1.dto;

import java.time.LocalDate;

public class ContattoDTO {
    private int id;
    private String nome;
    private  String cognome;
    private String numero;
    private String gruppo_appartenenza;
    private LocalDate data_di_nascita;
    private boolean preferito;

    public ContattoDTO(int id, String nome, String cognome, String numero, String gruppo_appartenenza, LocalDate data_di_nascita, boolean preferito) {
        this.id = id;
        this.nome = nome;
        this.cognome = cognome;
        this.numero = numero;
        this.gruppo_appartenenza = gruppo_appartenenza;
        this.data_di_nascita = data_di_nascita;
        this.preferito = preferito;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getGruppo_appartenenza() {
        return gruppo_appartenenza;
    }

    public void setGruppo_appartenenza(String gruppo_appartenenza) {
        this.gruppo_appartenenza = gruppo_appartenenza;
    }

    public LocalDate getData_di_nascita() {
        return data_di_nascita;
    }

    public void setData_di_nascita(LocalDate data_di_nascita) {
        this.data_di_nascita = data_di_nascita;
    }

    public boolean isPreferito() {
        return preferito;
    }

    public void setPreferito(boolean preferito) {
        this.preferito = preferito;
    }
}
