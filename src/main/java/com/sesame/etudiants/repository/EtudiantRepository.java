package com.sesame.etudiants.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.sesame.etudiants.model.Etudiant;

@Repository
public class EtudiantRepository {

	private final List<Etudiant> etudiants = new ArrayList<>();
	private long compteur = 4;

	public EtudiantRepository() {
		etudiants.add(new Etudiant(1L, "Amine", "amine@sesame.tn", "Informatique"));
		etudiants.add(new Etudiant(2L, "Sarra", "sarra@sesame.tn", "Informatique"));
		etudiants.add(new Etudiant(3L, "Youssef", "youssef@sesame.tn", "Gestion"));
	}

	public List<Etudiant> findAll() {
		return etudiants;
	}

	public Etudiant findById(Long id) {
		for (Etudiant e : etudiants) {
			if (e.getId().equals(id)) {
				return e;
			}
		}
		return null;
	}

	public List<Etudiant> findByFiliere(String filiere) {
		List<Etudiant> resultat = new ArrayList<>();
		for (Etudiant e : etudiants) {
			if (e.getFiliere() != null && e.getFiliere().equalsIgnoreCase(filiere)) {
				resultat.add(e);
			}
		}
		return resultat;
	}

	public Etudiant save(Etudiant etudiant) {
		etudiant.setId(compteur++);
		etudiants.add(etudiant);
		return etudiant;
	}

	public boolean deleteById(Long id) {
		Etudiant e = findById(id);
		if (e == null) {
			return false;
		}
		etudiants.remove(e);
		return true;
	}
}
