package com.example.cazzo1.service;

import com.example.cazzo1.dto.NumeroRubricheProprietariDTO;
import com.example.cazzo1.dto.ProprietarioNContattiDTO;
import com.example.cazzo1.dto.ProprietarioannoDTO;
import com.example.cazzo1.dto.RubricaDTO;
import com.example.cazzo1.entity.Rubrica;

import java.util.List;

public interface RubricaService {
    RubricaDTO creaRubrica(RubricaDTO rubrica);
    RubricaDTO getRubricaById(int id);
    List<RubricaDTO> getAllRubrica();
    RubricaDTO eliminaRubrica(int id);
    ProprietarioannoDTO visualizzaProprietarioAnnoCreazione(int id);
    RubricaDTO modificaProprietarioRubrica(int id, String nuovoNome);
    RubricaDTO moficicaAnnoRubrica(int id, int nuovoAnno);
    NumeroRubricheProprietariDTO getProprietariECount();
    ProprietarioannoDTO getRubricaVecchia();
    List<Integer> getAnniCreazione();
    ProprietarioNContattiDTO getNumeroContattiProprietario(int id);
}
