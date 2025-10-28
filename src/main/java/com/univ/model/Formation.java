package com.univ.model;

public class Formation {

	private int id ;
	private String titre ;
	private String formateur ;
	private String duree_heures ;
	private String prix ;
	public Formation(int id, String titre, String formateur, String duree_heures, String prix) {
		super();
		this.id = id;
		this.titre = titre;
		this.formateur = formateur;
		this.duree_heures = duree_heures;
		this.prix = prix;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTitre() {
		return titre;
	}
	public void setTitre(String titre) {
		this.titre = titre;
	}
	public String getFormateur() {
		return formateur;
	}
	public void setFormateur(String formateur) {
		this.formateur = formateur;
	}
	public String getDuree_heures() {
		return duree_heures;
	}
	public void setDuree_heures(String duree_heures) {
		this.duree_heures = duree_heures;
	}
	public String getPrix() {
		return prix;
	}
	public void setPrix(String prix) {
		this.prix = prix;
	}
	
	
	
}
