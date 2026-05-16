package sn.edu.isepat.dbe.p6.controller;

import org.springframework.web.bind.annotation.*;
import sn.edu.isepat.dbe.p6.entity.Pharmacie;
import sn.edu.isepat.dbe.p6.service.PharmacieService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/pharmacies")
public class PharmacieController {

    private final PharmacieService pharmacieService;

    public PharmacieController(PharmacieService pharmacieService) {
        this.pharmacieService = pharmacieService;
    }

    @PostMapping
    public Pharmacie ajouter(@RequestBody Pharmacie pharmacie) {
        return pharmacieService.save(pharmacie);
    }

    @GetMapping
    public List<Pharmacie> liste() {
        return pharmacieService.getAll();
    }

    @GetMapping("/recherche")
    public Optional<Pharmacie> rechercher(
            @RequestParam String nom,
            @RequestParam String localite
    ) {
        return pharmacieService.rechercher(nom, localite);
    }
}