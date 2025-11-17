package com.example.studentapi.service;

import com.example.studentapi.entity.Etudiant;
import com.example.studentapi.repository.EtudiantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EtudiantService {

    private final EtudiantRepository repository;

    public List<Etudiant> findAll() {
        return repository.findAll();
    }

    public Etudiant findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Étudiant non trouvé avec l'id : " + id));
    }

    public Etudiant save(Etudiant etudiant) {
        return repository.save(etudiant);
    }

    public Etudiant update(Long id, Etudiant etudiant) {
        Etudiant existant = findById(id);
        existant.setNom(etudiant.getNom());
        existant.setPrenom(etudiant.getPrenom());
        existant.setEmail(etudiant.getEmail());
        existant.setNiveau(etudiant.getNiveau());
        return repository.save(existant);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
