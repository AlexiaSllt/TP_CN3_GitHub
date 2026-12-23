/*
 * TDTP1 Exercice 2
 *Septembre 2026
 */
package exo2;

import java.util.Scanner;

/**
 *
 * @author alexi
 */
public class Exo2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
            int nb;     //nombre entiers à additionner
            //nb=5;
            Scanner sc= new Scanner(System.in);
            System.out.println("Entrer le nombre :");
            nb=sc.nextInt();
            int result;     //résultat
            int ind;     //indice
            result=0;
            
            //addition des nb premiers entiers
            ind=1;
            while(ind<=nb){
                result=result+ind;
                ind=ind+1;
            }
            //affichage du résultat
            System.out.println("la somme des "+nb+" entiers est: "+result);
        }
}