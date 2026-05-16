package sn.edu.isepat.dbe.p6.service;

import org.springframework.stereotype.Service;
import sn.edu.isepat.dbe.p6.entity.Pharmacie;
import sn.edu.isepat.dbe.p6.repository.PharmacieRepository;

import java.util.List;
import java.util.Optional;

@Service
public class PharmacieService {

    private final PharmacieRepository pharmacieRepository;

    public PharmacieService(PharmacieRepository pharmacieRepository) {
        this.pharmacieRepository = pharmacieRepository;
    }

    public Pharmacie save(Pharmacie pharmacie) {
        return pharmacieRepository.save(pharmacie);
    }

    public List<Pharmacie> getAll() {
        return pharmacieRepository.findAll();
    }

    public Optional<Pharmacie> rechercher(String nom, String localite) {
        return pharmacieRepository.findByNomAndLocalite(nom, localite);
    }
}