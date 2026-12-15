package com.example.cazzo1.service;

import com.example.cazzo1.dao.DAORubrica;
import com.example.cazzo1.dto.NumeroRubricheProprietariDTO;
import com.example.cazzo1.dto.ProprietarioNContattiDTO;
import com.example.cazzo1.dto.ProprietarioannoDTO;
import com.example.cazzo1.dto.RubricaDTO;
import com.example.cazzo1.entity.Rubrica;
import com.example.cazzo1.mapper.RubricaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class RubricaServiceImpl implements RubricaService {

    @Autowired
    private DAORubrica dao;

    @Override
    public RubricaDTO creaRubrica(RubricaDTO rubricadto) {
        Rubrica rubrica = RubricaMapper.daDTOaEntity(rubricadto);
        return RubricaMapper.daEntityADto(dao.creaRubrica(rubrica));
    }

    @Override
    public RubricaDTO getRubricaById(int id) {
        Rubrica rubrica = dao.getRubricaById(id);
        if(rubrica == null){
            throw new IllegalArgumentException("rubrica con id" +id+" non trovata");
        }
        return RubricaMapper.daEntityADto(rubrica);
    }

    @Override
    public List<RubricaDTO> getAllRubrica() {
        List<Rubrica>  lista = dao.getAllRubriche();
        return lista.stream().map(RubricaMapper::daEntityADto).toList();
    }

    @Override
    public RubricaDTO eliminaRubrica(int id) {
        Rubrica rubrica = dao.deleteRubrica(id);
        if(rubrica == null){
            throw new IllegalArgumentException("rubrica con id" +id+" non trovata");
        }
        return RubricaMapper.daEntityADto(rubrica);
    }

    @Override
    public ProprietarioannoDTO visualizzaProprietarioAnnoCreazione(int id) {
        Rubrica rubrica = dao.getRubricaById(id);
        if(rubrica == null){
            throw new IllegalArgumentException("rubrica con id" +id+" non trovata");
        }
        return new ProprietarioannoDTO(rubrica.getProprietario(), rubrica.getAnno_creazione());
    }

    @Override
    public RubricaDTO modificaProprietarioRubrica(int id, String nuovoNome) {

        Rubrica rubrica = dao.getRubricaById(id);
        if(rubrica == null){
            throw new IllegalArgumentException("rubrica con id" +id+" non trovata");
        }

        rubrica.setProprietario(nuovoNome);
        return RubricaMapper.daEntityADto(dao.creaRubrica(rubrica));
    }

    @Override
    public RubricaDTO moficicaAnnoRubrica(int id, int nuovoAnno) {
        Rubrica rubrica = dao.getRubricaById(id);
        if(rubrica == null){
            throw new IllegalArgumentException("rubrica con id" +id+" non trovata");
        }

        rubrica.setAnno_creazione(nuovoAnno);
        return RubricaMapper.daEntityADto(dao.creaRubrica(rubrica));
    }

    @Override
    public NumeroRubricheProprietariDTO getProprietariECount() {
        List<Rubrica> rubriche = dao.getAllRubriche();
        List<String> p = rubriche.stream().map( a -> a.getProprietario()).toList();
        return new NumeroRubricheProprietariDTO(p, p.size());
    }

    @Override
    public ProprietarioannoDTO getRubricaVecchia() {
        List<Rubrica> rubriche = dao.getAllRubriche();
        Rubrica rubricaVecchia = rubriche.stream().min(Comparator.comparingInt(Rubrica::getAnno_creazione)).orElseThrow();
        return new ProprietarioannoDTO(rubricaVecchia.getProprietario(), rubricaVecchia.getAnno_creazione());
    }

    @Override
    public List<Integer> getAnniCreazione() {
        List<Rubrica> rubriche = dao.getAllRubriche();
        return rubriche.stream().map( r -> r.getAnno_creazione()).sorted().toList();
    }

    @Override
    public ProprietarioNContattiDTO getNumeroContattiProprietario(int id) {
        Rubrica rubrica = dao.getRubricaById(id);
        return new ProprietarioNContattiDTO(rubrica.getProprietario(), rubrica.getListaContatti().size());
    }
}
