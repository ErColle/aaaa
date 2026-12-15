package com.example.cazzo1.mapper;

import com.example.cazzo1.dto.RubricaDTO;
import com.example.cazzo1.entity.Rubrica;

import java.util.stream.Collectors;

public class RubricaMapper {
    public static RubricaDTO daEntityADto(Rubrica rubrica){
        return new RubricaDTO(rubrica.getId(),
                rubrica.getProprietario(),
                rubrica.getAnno_creazione(),
                rubrica.getListaContatti().stream().map(ContattoMapper::daContattoaContattoDTO).collect(Collectors.toSet()));
    }

    public static Rubrica daDTOaEntity(RubricaDTO dto){
        return new Rubrica(dto.getId(),
                dto.getProprietario(),
                dto.getAnno_creazione());
    }

}
