package com.example.cazzo1.mapper;

import com.example.cazzo1.dto.ContattoDTO;
import com.example.cazzo1.entity.Contatto;

public class ContattoMapper {
    public static Contatto daContattoDTOaContatto(ContattoDTO dto){
        return new Contatto(
                dto.getId(),
                dto.getNome(),
                dto.getCognome(),
                dto.getNumero(),
                dto.getGruppo_appartenenza(),
                dto.getData_di_nascita(),
                dto.isPreferito()
        );
    }

    public static ContattoDTO daContattoaContattoDTO(Contatto c){
        return new ContattoDTO(
                c.getId(),
                c.getNome(),
                c.getCognome(),
                c.getNumero(),
                c.getGruppo_appartenenza(),
                c.getData_di_nascita(),
                c.isPreferito()
        );
    }
}
