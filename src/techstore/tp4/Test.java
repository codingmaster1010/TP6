
package techstore;

import java.util.ArrayList;
import java.util.Scanner;

public class Test {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> noms = new ArrayList<String>();

        noms.add("Dell Vostro 3500");
        noms.add("JBL T125BT");
        noms.add("INFINIX Hot 10");
        noms.add("Micro Casque 588 Filaire");
        noms.add("NOKIA C1");

        ArrayList<Double> prix = new ArrayList<Double>();

        prix.add(1999.0);
        prix.add(129.0);
        prix.add(439.0);
        prix.add(9.9);
        prix.add(185.0);

        ArrayList<Long> quantites = new ArrayList<Long>();

        quantites.add(10L);
        quantites.add(15L);
        quantites.add(20L);
        quantites.add(30L);
        quantites.add(12L);

        Stock stock = new Stock(noms, prix, quantites);

        int choix;

        do {

            System.out.println("\n========== GESTION DU STOCK TECHSTORE ==========");
            System.out.println("0 - Ajouter un article");
            System.out.println("1 - Augmenter la quantite d'un article");
            System.out.println("2 - Modifier un article");
            System.out.println("3 - Supprimer un article");
            System.out.println("4 - Consulter le stock");
            System.out.println("5 - Quitter");

            System.out.print("Donner votre choix : ");
            choix = Integer.parseInt(sc.nextLine());

            switch (choix) {

                case 0:

                    System.out.print("Donner le nom : ");
                    String nom = sc.nextLine();

                    System.out.print("Donner le prix : ");
                    double p = Double.parseDouble(sc.nextLine());

                    System.out.print("Donner la quantite : ");
                    long q = Long.parseLong(sc.nextLine());

                    if (p >= 0 && q >= 0) {
                        stock.ajouterArticle(nom, p, q);
                    } else {
                        System.out.println("Valeurs invalides !");
                    }

                    break;

                case 1:

                    System.out.println(stock);

                    System.out.print("Donner la reference : ");
                    String ref1 = sc.nextLine();

                    System.out.print("Donner la quantite a ajouter : ");
                    long q1 = Long.parseLong(sc.nextLine());

                    if (stock.trouverArticle(ref1) != null && q1 > 0) {
                        stock.incrementerQuantiteArticle(ref1, q1);
                        System.out.println("Quantite augmentee !");
                    } else {
                        System.out.println("Article introuvable ou quantite invalide !");
                    }

                    break;

                case 2:

                    System.out.println(stock);

                    System.out.print("Donner la reference : ");
                    String ref2 = sc.nextLine();

                    if (stock.trouverArticle(ref2) != null) {

                        System.out.print("Donner le nouveau nom : ");
                        String nouveauNom = sc.nextLine();

                        System.out.print("Donner le nouveau prix : ");
                        double nouveauPrix = Double.parseDouble(sc.nextLine());

                        System.out.print("Donner la nouvelle quantite : ");
                        long nouvelleQuantite = Long.parseLong(sc.nextLine());

                        if (nouveauPrix >= 0 && nouvelleQuantite >= 0) {
                            stock.modifierArticle(ref2, nouveauNom,
                                    nouveauPrix, nouvelleQuantite);
                        } else {
                            System.out.println("Valeurs invalides !");
                        }

                    } else {
                        System.out.println("Article introuvable !");
                    }

                    break;

                case 3:

                    System.out.println(stock);

                    System.out.print("Donner la reference : ");
                    String ref3 = sc.nextLine();

                    stock.supprimerArticle(ref3);

                    break;

                case 4:

                    System.out.println("\n========== LISTE DES ARTICLES ==========");
                    System.out.println(stock);
                    System.out.println("Nombre d'articles : " + stock.getArticleNb());

                    break;

                case 5:

                    System.out.println("Fin du programme !");

                    break;

                default:

                    System.out.println("Choix invalide !");
            }

        } while (choix != 5);

        sc.close();
    }
}
