package techstore;
import java.util.Scanner;
public class Article {
	private static int compteur;
	private int id;
	private String nom;
	private String reference;
	private double prix;
	public Article( String nom, double prix) {
		super();
		this.id = ++compteur;
		this.nom = nom;
		setReference(nom);
		this.prix = prix;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public String getReference() {
		return reference;
	}
	public void setReference(String reference) {
		this.reference = reference;
	}
	public double getPrix() {
		return prix;
	}
	public void setPrix(double prix) {
		this.prix = prix;
	}
	public void modifier(String nouveauNom) {
	    Scanner sc = new Scanner(System.in);

	    this.nom = nouveauNom;

	    System.out.print("Donner la nouvelle référence : ");
	    this.reference = sc.nextLine();
	
	}
	public void modifier(String nouveauNom, double nouveauPrix) {
	    Scanner sc = new Scanner(System.in);

	    this.nom = nouveauNom;
	    this.prix = nouveauPrix;

	    System.out.print("Donner la nouvelle référence : ");
	    this.reference = sc.nextLine();
	}
	public String toString() {
		return "Article [id=" + id + ", nom=" + nom + ", reference=" + reference + ", prix=" + prix + "]";
	}

}
