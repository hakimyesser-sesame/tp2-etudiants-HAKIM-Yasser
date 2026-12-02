package com.sesame.etudiants.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sesame.etudiants.model.Etudiant;
import com.sesame.etudiants.repository.EtudiantRepository;

@Service
public class EtudiantService {

	private final EtudiantRepository repository;

	public EtudiantService(EtudiantRepository repository) {
		this.repository = repository;
	}

	public List<Etudiant> lister() {
		return repository.findAll();
	}

	public Etudiant trouver(Long id) {
		return repository.findById(id);
	}

	public List<Etudiant> rechercherParFiliere(String filiere) {
		return repository.findByFiliere(filiere);
	}

	public Etudiant creer(Etudiant etudiant) {
		if (etudiant.getNom() == null || etudiant.getNom().isBlank()) {
			throw new IllegalArgumentException("Le nom est obligatoire");
		}
		if (etudiant.getEmail() == null || etudiant.getEmail().isBlank()) {
			throw new IllegalArgumentException("L'email est obligatoire");
		}
		return repository.save(etudiant);
	}

	public boolean supprimer(Long id) {
		return repository.deleteById(id);
	}
}
