package techstore;

public class Personne {
	private String cin;
	private String nom;
	private String prenom ;
	private Addresse addresse ;
	public Personne(String cin,String nom,String prenom,Addresse addresse) {
		this.cin=cin;
		this.nom=nom;
		this.prenom=prenom;
		this.addresse=addresse;
	}
	
		
	public Personne(String cin,String nom,String prenom,String gouvernerat,int codePostal) {
		
		this.cin=cin;
		this.nom=nom;
		this.prenom=prenom;
		this.addresse= new Addresse(gouvernerat,codePostal);
	
	}
	public String getcin() {
		return cin;
	}
	public String getnom() {
		return nom;
	}
	public String getprenom() {
		return prenom;
	}
	public Addresse getaddresse() {
		return addresse;
	}
	public void setcin(String cin) {
		this.cin=cin;	
	}
	public void setNom(String nom) {
		this.nom=nom;	
	}
	public void setPrenom(String prenom) {
		this.prenom=prenom;	
	}
	public void setAddresse(Addresse addresse) {
		this.addresse=addresse;	
	}
	public String toString() {
		return "Personne[ cin" +this.cin + "nom"+ this.nom +"prenom"+this.prenom +"addresse"+this.addresse + "]";
	}

}
