package techstore;

public class Element {
	private long quantite;
	private Article article ;
	public Element(long quantite, Article article) {
		this.quantite=quantite;
		this.article=article;
		
	}
	public Element(int id, String nom, String reference, double prix,long quantite, Article article) {
		this.quantite=quantite;
		this.article= new Article(  nom,   prix);	
	}
	public Article getarticle() {
		return article ;
	}
	public long getquantite() {
		return quantite;	
	}
	public void setarticle(Article article) {
		this .article=article;
	}
	public void setquantite(long quantite) {
		this.quantite=quantite;
	}	
	public String getNomArticle() {
		return article.getNom() ;
	}
	public String getReference() {
		return article.getReference();
	}
	public double getPrix() {
		return article.getPrix();
	}
	public void incrementerQuantite(long quantite) {
	    if (quantite > 0) {
	        this.quantite += quantite;
	    }
	}

	public void decrementerQuantite(long quantite) {
	    if (quantite > 0 && this.quantite >= quantite) {
	        this.quantite -= quantite;
	    }
	}
	public void modifier(String nom,double prix,long quantite) {
		this .article = new Article(nom,prix); 
		setquantite(quantite);
	}
	public boolean equals(String reference) {
		return String.valueOf(article.getReference()).equals(reference);
		
	}
	public boolean equals(Article article) {
		return this.article.getReference().equals(article.getReference());
	}
	public String ToString() {
		return "Element [article="+article.toString()+"quantité="+quantite+"]";
	}
	

}
