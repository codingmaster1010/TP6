
package techstore.tp6;

import java.util.Scanner;
import techstore.Stock;

public class Test {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Stock stock = new Stock();

        Administrateur gerant =
            new Administrateur("Ali", 40, 22123456, stock);

        Client client =
            new Client("Sami", 22, 55123456);

        int choixPrincipal;

        do {

            System.out.println("\n===== TECHSTORE =====");
            System.out.println("0 : Gerant");
            System.out.println("1 : Client");
            System.out.println("2 : Quitter");
            System.out.print("Votre choix : ");

            choixPrincipal = Integer.parseInt(sc.nextLine());

            if (choixPrincipal == 0) {

                int choixGerant;

                do {

                    System.out.println("\n===== MENU GERANT =====");
                    System.out.println("0 : Ajouter un article");
                    System.out.println("1 : Modifier un article");
                    System.out.println("2 : Supprimer un article");
                    System.out.println("3 : Afficher le stock");
                    System.out.println("4 : Afficher par prix croissant");
                    System.out.println("5 : Afficher par prix decroissant");
                    System.out.println("6 : Quitter");

                    System.out.print("Votre choix : ");
                    choixGerant = Integer.parseInt(sc.nextLine());

                    switch (choixGerant) {

                        case 0:

                            System.out.print("Nom de l'article : ");
                            String nom = sc.nextLine();

                            System.out.print("Prix : ");
                            double prix =
                                Double.parseDouble(sc.nextLine());

                            System.out.print("Quantite : ");
                            long quantite =
                                Long.parseLong(sc.nextLine());

                            gerant.ajouterArticle(nom, prix, quantite);

                            break;

                        case 1:

                            System.out.print("Reference de l'article : ");
                            String reference = sc.nextLine();

                            System.out.print("Nouveau nom : ");
                            String nouveauNom = sc.nextLine();

                            System.out.print("Nouveau prix : ");
                            double nouveauPrix =
                                Double.parseDouble(sc.nextLine());

                            System.out.print("Nouvelle quantite : ");
                            long nouvelleQuantite =
                                Long.parseLong(sc.nextLine());

                            gerant.modifierArticle(
                                reference,
                                nouveauNom,
                                nouveauPrix,
                                nouvelleQuantite
                            );

                            break;

                        case 2:

                            System.out.print("Reference : ");
                            reference = sc.nextLine();

                            gerant.supprimerArticle(reference);

                            break;

                        case 3:

                            gerant.afficherStock();

                            break;

                        case 4:

                            gerant.getStock().afficherCroissant();

                            break;

                        case 5:

                            gerant.getStock().afficherDecroissant();

                            break;

                        case 6:

                            System.out.println("Retour au menu principal");

                            break;

                        default:

                            System.out.println("Choix invalide !");
                    }

                } while (choixGerant != 6);

            } else if (choixPrincipal == 1) {

                System.out.println("\nBonjour cher/chère client(e)");

                int choixClient;

                do {

                    System.out.println("\n===== MENU CLIENT =====");
                    System.out.println("0 : Ajouter un article au panier");
                    System.out.println("1 : Consulter mon panier");
                    System.out.println("2 : Consulter les articles en stock");
                    System.out.println("3 : Mettre a jour la quantite");
                    System.out.println("4 : Supprimer un article du panier");
                    System.out.println("5 : Finaliser la commande");
                    System.out.println("6 : Annuler la commande");
                    System.out.println("7 : Quitter");

                    System.out.print("Votre choix : ");
                    choixClient = Integer.parseInt(sc.nextLine());

                    switch (choixClient) {

                        case 0:

                            System.out.print("Reference : ");
                            String reference = sc.nextLine();

                            System.out.print("Quantite souhaitee : ");
                            long quantite =
                                Long.parseLong(sc.nextLine());

                            client.ajouterAuPanier(
                                stock, reference, quantite
                            );

                            break;

                        case 1:

                            client.afficherMonPanier();

                            break;

                        case 2:

                            System.out.println("\n===== STOCK =====");
                            System.out.println(stock);

                            break;

                        case 3:

                            System.out.print("Reference : ");
                            reference = sc.nextLine();

                            System.out.print("Nouvelle quantite : ");
                            quantite =
                                Long.parseLong(sc.nextLine());

                            client.mettreAjourQuantite(
                                reference, quantite
                            );

                            break;

                        case 4:

                            System.out.print("Reference : ");
                            reference = sc.nextLine();

                            client.supprimerArticle(reference);

                            break;

                        case 5:

                            client.finaliserCommande(stock);

                            break;

                        case 6:

                            client.annulerCommande();

                            break;

                        case 7:

                            System.out.println("Retour au menu principal");

                            break;

                        default:

                            System.out.println("Choix invalide !");
                    }

                } while (choixClient != 7);

            } else if (choixPrincipal == 2) {

                System.out.println("Au revoir !");

            } else {

                System.out.println("Choix invalide !");
            }

        } while (choixPrincipal != 2);

        sc.close();
    }
}
