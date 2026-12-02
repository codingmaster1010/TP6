
package techstore.tp6;

import techstore.Stock;
import techstore.Element;

import java.util.ArrayList;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;

public class Client extends techstore.Personne {

    private ArrayList<Element> panier;
    private static int idFacture = 0;

    public Client(String nom, int age, int telephone,
                  ArrayList<Element> panier) {
        super(nom, age, telephone);
        this.panier = panier;
    }

    public Client(String nom, int age, int telephone) {
        super(nom, age, telephone);
        panier = new ArrayList<Element>();
    }

    public ArrayList<Element> getPanier() {
        return panier;
    }

    public void setPanier(ArrayList<Element> panier) {
        this.panier = panier;
    }

    public Element trouverArticle(String reference) {
        for (Element e : panier) {
            if (e.getReference().equals(reference)) {
                return e;
            }
        }
        return null;
    }

    public void ajouterAuPanier(Stock stock, String reference,
                                long quantite) {

        Element articleStock = stock.trouverArticle(reference);

        if (articleStock == null) {
            System.out.println("Article introuvable !");
            return;
        }

        Element e = trouverArticle(reference);

        long quantitePanier = 0;

        if (e != null) {
            quantitePanier = e.getquantite();
        }

        if (quantite <= 0 ||
            quantite > articleStock.getquantite() - quantitePanier) {
            System.out.println("Quantite indisponible !");
            return;
        }

        if (e != null) {
            e.incrementerQuantite(quantite);
        } else {
            panier.add(new Element(quantite, articleStock.getarticle()));
        }

        System.out.println("Article ajoute au panier !");
    }

    public void mettreAjourQuantite(String reference, long quantite) {

        Element e = trouverArticle(reference);

        if (e != null && quantite > 0) {
            e.setquantite(quantite);
            System.out.println("Quantite modifiee !");
        } else {
            System.out.println("Article introuvable ou quantite invalide !");
        }
    }

    public void supprimerArticle(String reference) {

        Element e = trouverArticle(reference);

        if (e != null) {
            panier.remove(e);
            System.out.println("Article supprime !");
        } else {
            System.out.println("Article introuvable !");
        }
    }

    public void annulerCommande() {
        panier.clear();
        System.out.println("Panier vide !");
    }

    @Override
    public String toString() {

        String resultat = super.toString() + "\nMon panier :\n";

        for (Element e : panier) {
            resultat += e.ToString() + "\n";
        }

        return resultat;
    }

    public void afficherMonPanier() {
        System.out.println(toString());
    }

    public void afficherStockCroissant(Stock stock) {
        stock.afficherCroissant();
    }

    public void afficherStockDecroissant(Stock stock) {
        stock.afficherDecroissant();
    }

    public double genererFacture() {

        double total = 0;

        String facture =
            "Article\tQuantite\tPrix unitaire\n";

        String path = "factures/";

        File dossier = new File(path);
        dossier.mkdirs();

        String file = path + "Facture_" + idFacture + ".txt";

        for (Element e : panier) {

            total += e.getPrix() * e.getquantite();

            facture += e.getReference() + "\t"
                    + e.getquantite() + "\t"
                    + e.getPrix() + "\n";
        }

        facture += "\n------------------------------\n";
        facture += "Total : " + total + " DT";

        try {
            BufferedWriter br =
                new BufferedWriter(new FileWriter(file));

            br.write(facture);
            br.close();

            System.out.println("Facture generee : " + file);

        } catch (IOException e) {
            e.printStackTrace();
        }

        idFacture++;

        return total;
    }

    public void finaliserCommande(Stock stock) {

        if (panier.isEmpty()) {
            System.out.println("Votre panier est vide !");
            return;
        }

        for (Element e : panier) {

            Element disponible = stock.trouverArticle(e.getReference());

            if (disponible == null ||
                disponible.getquantite() < e.getquantite()) {

                System.out.println("Stock insuffisant !");
                return;
            }
        }

        double total = genererFacture();

        for (Element e : panier) {
            stock.decrementerQuantiteArticle(
                e.getReference(), e.getquantite());
        }

        System.out.println("Total de votre achat : " + total + " DT");

        panier.clear();

        System.out.println("Commande finalisee !");
    }
}
