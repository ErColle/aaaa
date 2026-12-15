package com.example.cazzo1.dto;

import java.util.List;

public class NumeroRubricheProprietariDTO {
    List<String> propriietari;
    private int numeroProprietari;

    public NumeroRubricheProprietariDTO(List<String> propriietari, int numeroProprietari) {
        this.propriietari = propriietari;
        this.numeroProprietari = numeroProprietari;
    }

    public List<String> getPropriietari() {
        return propriietari;
    }

    public void setPropriietari(List<String> propriietari) {
        this.propriietari = propriietari;
    }

    public int getNumeroProprietari() {
        return numeroProprietari;
    }

    public void setNumeroProprietari(int numeroProprietari) {
        this.numeroProprietari = numeroProprietari;
    }
}
