package com.example.clubesrelacionales.controller;

import com.example.clubesrelacionales.model.Club;
import com.example.clubesrelacionales.model.Competicion;
import com.example.clubesrelacionales.repository.ClubRepository;
import com.example.clubesrelacionales.repository.EntrenadorRepository;
import com.example.clubesrelacionales.repository.AsociacionRepository;
import com.example.clubesrelacionales.repository.CompeticionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/clubes")
public class ClubController {

    @Autowired
    private ClubRepository clubRepository;

    @Autowired
    private EntrenadorRepository entrenadorRepository;

    @Autowired
    private AsociacionRepository asociacionRepository;

    @Autowired
    private CompeticionRepository competicionRepository;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("clubes", clubRepository.findAll());
        return "clubes";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("club", new Club());
        model.addAttribute("entrenadores", entrenadorRepository.findAll());
        model.addAttribute("asociaciones", asociacionRepository.findAll());
        model.addAttribute("competiciones", competicionRepository.findAll());
        return "form_club";
    }

    @PostMapping
    public String guardar(@ModelAttribute Club club, @RequestParam(required = false) List<Long> competicionIds) {
        if (competicionIds != null) {
            List<Competicion> comps = competicionRepository.findAllById(competicionIds);
            club.setCompeticiones(comps);
        }
        clubRepository.save(club);
        return "redirect:/clubes";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Club c = clubRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Id inválido: " + id));
        model.addAttribute("club", c);
        model.addAttribute("entrenadores", entrenadorRepository.findAll());
        model.addAttribute("asociaciones", asociacionRepository.findAll());
        model.addAttribute("competiciones", competicionRepository.findAll());
        return "form_club";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        clubRepository.deleteById(id);
        return "redirect:/clubes";
    }
}
