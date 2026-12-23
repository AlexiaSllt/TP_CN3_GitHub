/*
 *TPTD1 Exercice 3
 *Septembre 2026
 */
package exo3;

/**
 *
 * @author alexi
 */
public class Exo3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args){
          int nb;    //nombre d'entiers à additionner
          int result;   //résultat
          int ind;   //indice
        
          nb=5;
        
          //Première boucle
          ind=1;
          result=0;
          while(ind<=nb){
              result=result+ind;
              ind=ind+1;
            }
          //affichage du résultat
          System.out.println("la somme des"+nb+"entiers est: "+result);
          
          //Deuxième boucle
          ind=1;
          result=0;
          while(ind<=nb){
              result=result+(ind++);
          }
          
          //affichage du résultat
          System.out.println("la somme des "+nb+"entiers est: "+result);
          
          
          //Troisème boucle
          ind=1;
          result=0;
          while (ind<=nb){
              result=result+(++ind);
          }
          
          //affichage du résultat
          System.out.println("la somme des "+nb+"entiers est: "+result);
    }
    
}
