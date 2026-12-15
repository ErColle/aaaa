package com.example.cazzo1.dto;

public class ProprietarioNContattiDTO {
    private String proprietario;
    private int n_contatti;

    public ProprietarioNContattiDTO(String proprietario, int n_contatti) {
        this.proprietario = proprietario;
        this.n_contatti = n_contatti;
    }

    public String getProprietario() {
        return proprietario;
    }

    public void setProprietario(String proprietario) {
        this.proprietario = proprietario;
    }

    public int getN_contatti() {
        return n_contatti;
    }

    public void setN_contatti(int n_contatti) {
        this.n_contatti = n_contatti;
    }


}
