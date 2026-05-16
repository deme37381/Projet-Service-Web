package sn.edu.isepat.dbe.p6.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.edu.isepat.dbe.p6.entity.Pharmacie;

import java.util.Optional;

public interface PharmacieRepository extends JpaRepository<Pharmacie, Long> {

    Optional<Pharmacie> findByNomAndLocalite(String nom, String localite);

}