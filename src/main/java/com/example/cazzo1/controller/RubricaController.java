package com.example.cazzo1.controller;

import com.example.cazzo1.dto.NumeroRubricheProprietariDTO;
import com.example.cazzo1.dto.ProprietarioNContattiDTO;
import com.example.cazzo1.dto.ProprietarioannoDTO;
import com.example.cazzo1.dto.RubricaDTO;
import com.example.cazzo1.service.RubricaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/rubriche")
public class RubricaController {
    @Autowired
    private RubricaService service;

    @PostMapping(path = "")
    public RubricaDTO creaRubrica(@RequestBody RubricaDTO dto){
        return service.creaRubrica(dto);
    }

    @GetMapping(path = "/{id}")
    public RubricaDTO getRubricaById(@PathVariable int id){
        return service.getRubricaById(id);
    }

    @GetMapping(path = "")
    public List<RubricaDTO> getAllRubriche(){
        return service.getAllRubrica();
    }

    @DeleteMapping(path = "/{id}")
    public RubricaDTO deleteRubrica(@PathVariable int id){
        return service.eliminaRubrica(id);
    }

    @PatchMapping(path = "/{id}/aggiornanome")
    public RubricaDTO updateNomeProprietario(@PathVariable int id, @RequestParam String nuovoNome){
        return service.modificaProprietarioRubrica(id, nuovoNome);
    }

    @GetMapping(path = "/{id}/proprietario")
    public ProprietarioannoDTO getProprietario(@PathVariable int id){
        return service.visualizzaProprietarioAnnoCreazione(id);
    }

    @PatchMapping(path = "/{id}/aggiornaanno")
    public RubricaDTO updateAnnoRubrica(@PathVariable int id, @RequestParam int nuovoAnno){
        return service.moficicaAnnoRubrica(id, nuovoAnno);
    }

    @GetMapping(path = "/proprietariInfp")
    public NumeroRubricheProprietariDTO getProprietari(){
        return service.getProprietariECount();
    }

    @GetMapping(path = "/rubricaVecchia")
    public ProprietarioannoDTO getRubricaVecchia(){
        return service.getRubricaVecchia();
    }

    @GetMapping(path = "/anniCreazione")
    public List<Integer> getAnniCreazione(){
        return service.getAnniCreazione();
    }

    @GetMapping(path = "/{id}/proprietario/contattiTot")
    public ProprietarioNContattiDTO getNContattiProprietario(@PathVariable int id){
        return service.getNumeroContattiProprietario(id);
    }
}
