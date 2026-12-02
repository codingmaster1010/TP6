
package techstore;
import java.util.Arrays;
import java.util.Collections;

import java.util.ArrayList;

public class Stock {

    private ArrayList<Element> articleList;

    public Stock() {
        articleList = new ArrayList<Element>();
    }

    public Stock(ArrayList<Element> articleList) {
        this.articleList = new ArrayList<Element>(articleList);
    }

    public Stock(ArrayList<String> noms, ArrayList<Double> prix,
                 ArrayList<Long> quantites) {

        articleList = new ArrayList<Element>();

        if (noms.size() != prix.size() || noms.size() != quantites.size()) {
            throw new IllegalArgumentException("Les listes doivent avoir la meme taille !");
        }

        for (int i = 0; i < noms.size(); i++) {
            Article article = new Article(noms.get(i), prix.get(i));
            Element e = new Element(quantites.get(i), article);
            articleList.add(e);
        }
    }

    public ArrayList<Element> getArticleList() {
        return articleList;
    }

    public int getArticleNb() {
        return articleList.size();
    }

    public void setArticleList(ArrayList<Element> articleList) {
        this.articleList = new ArrayList<Element>(articleList);
    }

    public void ajouterArticle(Article article, long quantite) {
        if (article != null && quantite >= 0) {
            Element e = new Element(quantite, article);
            articleList.add(e);
        }
    }

    public void ajouterArticle(String nom, double prix, long quantite) {
        if (nom != null && prix >= 0 && quantite >= 0) {
            Article article = new Article(nom, prix);
            Element e = new Element(quantite, article);
            articleList.add(e);
        }
    }

    public Element trouverArticle(String reference) {
        for (Element e : articleList) {
            if  (e.getReference().equals(reference)) {
                return e;
            }
        }
        return null;
    }

    public void modifierArticle(String reference, String nom,
                                 double prix, long quantite) {

        Element e = trouverArticle(reference);

        if (e != null && nom != null && prix >= 0 && quantite >= 0) {
            e.modifier(nom, prix, quantite);
            System.out.println("Article modifie avec succes !");
        } else {
            System.out.println("Article introuvable ou valeurs invalides !");
        }
    }

    public void supprimerArticle(String reference) {
        Element e = trouverArticle(reference);

        if (e != null) {
            articleList.remove(e);
            System.out.println("Article supprime avec succes !");
        } else {
            System.out.println("Article introuvable !");
        }
    }

    public void incrementerQuantiteArticle(String reference, long quantite) {
        Element e = trouverArticle(reference);

        if (e != null && quantite > 0) {
            e.incrementerQuantite(quantite);
        } else {
            System.out.println("Article introuvable ou quantite invalide !");
        }
    }

    public void decrementerQuantiteArticle(String reference, long quantite) {
        Element e = trouverArticle(reference);

        if (e != null && quantite > 0) {
            e.decrementerQuantite(quantite);
        } else {
            System.out.println("Article introuvable ou quantite invalide !");
        }
    }

    @Override
    public String toString() {
        String resultat = "";

        for (Element e : articleList) {
            resultat += "ID : " + e.getarticle().getId()
                    + "\nNom : " + e.getNomArticle()
                    + "\nReference : " + e.getReference()
                    + "\nPrix : " + e.getPrix()
                    + "\nQuantite : " + e.getquantite()
                    + "\n-------------------------\n";
        }

        return resultat;
    }
    
   

   

public void afficherCroissant() {

    ArrayList<Element> liste =
        new ArrayList<Element>(articleList);

    Collections.sort(liste, new SortbyPrice());

    System.out.println("===== TRI CROISSANT =====");

    for (Element e : liste) {
        System.out.println(e.ToString());
    }
}

public void afficherDecroissant() {

    ArrayList<Element> liste =
        new ArrayList<Element>(articleList);

    Collections.sort(liste, new SortbyPrice().reversed());

    System.out.println("===== TRI DECROISSANT =====");

    for (Element e : liste) {
        System.out.println(e.ToString());
    }
}
 
}
