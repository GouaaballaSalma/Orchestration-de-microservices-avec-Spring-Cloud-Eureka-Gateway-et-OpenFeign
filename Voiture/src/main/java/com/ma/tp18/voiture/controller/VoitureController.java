package com.ma.tp18.voiture.controller;

import com.ma.tp18.voiture.entities.Voiture;
import com.ma.tp18.voiture.repository.VoitureRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class VoitureController {

    private final VoitureRepository voitureRepository;

    public VoitureController(VoitureRepository voitureRepository) {
        this.voitureRepository = voitureRepository;
    }

    @GetMapping("/voitures")
    public List<Voiture> getAllVoitures() {
        return voitureRepository.findAll();
    }
}