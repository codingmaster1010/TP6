package techstore;

public class Addresse {
	private String gouvernerat;
	private int codePostal;
	public Addresse (String gouvernerat,int codePostal) {
		this.codePostal=codePostal;
		this.gouvernerat=gouvernerat;
	}
	public String getGouvernerat() {
		return gouvernerat;
	}
	public int getcodePostal() {
		return codePostal;
	}
	public String toString() {
		return"Address[gouvernerat="+  this .gouvernerat+"codePostal=" +this.codePostal+ "]";
		
	}

}
