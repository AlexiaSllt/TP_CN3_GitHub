/*
 *BIALEK Maxandre
 *SIELLET Alexia
 *Groupe DA
 */
package tpjeu;

import java.util.Scanner;
import java.util.Random;

/**
 *
 * @author alexi
 */
public class TPJeu {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        final String pseudo; //pseudo joueur        
        int[][] grille; //grille du joueur
        boolean medRouge = false, medVerte = false, medJaune = false, medBleue = false; //Etat de chaque médaille
        int nbreVides; //nombre de cases vides

        final int rouge = 1;
        final int vert = 2;
        final int jaune = 3;
        final int bleue = 4;

        Scanner sc = new Scanner(System.in);

        System.out.println("Quel est votre pseudo? ");
        pseudo = sc.nextLine();
        grille = new int[4][4];

        System.out.println("Voici votre grille de jeu: ");
        System.out.print("   ");
        for (int entete = 0; entete < grille.length; entete++) {
            System.out.print(" " + (entete + 1) + "  ");
        }
        System.out.println();
        for (int ligne = 0; ligne < grille.length; ligne++) {
            System.out.print((ligne + 1) + " | ");
            for (int i = 0; i < grille.length; i++) {
                System.out.print(grille[ligne][i] + " | ");
            }

            System.out.println();
        }

        System.out.println("Tirage au sort de deux pions : ");
        Random gen = new Random();
        int coul1 = gen.nextInt(rouge, bleue + 1);
        int coul2 = gen.nextInt(rouge, bleue + 1);
        while (coul1 == coul2) {
            coul2 = gen.nextInt(rouge, bleue + 1);
        }

        String[] Couleurs = {"", "Rouge", "Vert", "Jaune", "Bleue"};
        String[] CouleursMarker = {"", "\u001B[31m", "\u001B[32m", "\u001B[33m", "\u001B[34m"};

        System.out.println(CouleursMarker[coul1] + Couleurs[coul1] + " \u001B[0m et " + CouleursMarker[coul2] + Couleurs[coul2] + " \u001B[0m");

        System.out.println(pseudo + ", quel pion choisis-tu ?\n"
                + CouleursMarker[coul1] + coul1+":"+ Couleurs[coul1] + "\n"
                + CouleursMarker[coul2] + coul2 +":"+ Couleurs[coul2]);
        int pionTexte = sc.nextInt();
        System.out.println(CouleursMarker[pionTexte] + pseudo + " a choisi le pion " + Couleurs[pionTexte]);
        int pion = 0;
//        boolean casecorrecte=false;
//        
//        while(casecorrecte==false){
//            switch(pionTexte.toLowerCase().trim()){
//               case "rouge" -> {pion = 1; casecorrecte = true;};
//               case "vert" -> {{pion = 2}{casecorrecte = true}};
//               case "jaune" -> {{pion = 3}{casecorrecte = true}}; 
//               case "bleue" -> {{pion = 4}{casecorrecte = true}};
//               default -> System.out.println(" Ceci n'est pas un pion");
//            }
//        }

        System.out.println(pseudo + ", quelle case choisis-tu ?");

        System.out.println("La ligne: ");
        int Ligne = sc.nextInt();

        System.out.println("La colonne: ");
        int Colonne = sc.nextInt();

        grille[Ligne - 1][Colonne - 1] = pion;

        System.out.print("   ");
        for (int entete = 0; entete < grille.length; entete++) {
            System.out.print(" " + (entete + 1) + "  ");
        }
        System.out.println();
        for (int ligne = 0; ligne < grille.length; ligne++) {
            System.out.print((ligne + 1) + " | ");
            for (int i = 0; i < grille.length; i++) {
                System.out.print(grille[ligne][i] + " | ");
            }
            System.out.println();
        }
    }

}
