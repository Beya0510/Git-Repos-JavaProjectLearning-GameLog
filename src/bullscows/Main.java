package bullscows;
import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        String secret = "9305";
        String guess = scanner.nextLine();  // Utilisateur tape un nombre.

        int bulls = 0;
        int cows = 0;

        // Calcul des bulls
        for(int i = 0; i < 4; i++){
            if(guess.charAt(i) == secret.charAt(i)) {
                bulls++;
            }
        }

        // Calcul des cows
        for(int i = 0; i < 4; i++){
            char g = guess.charAt(i);
        }
        System.out.println("Grade: ");

        if(bulls == 0 && cows == 0){
            System.out.println("None. The secret code is " + secret + ".");
        }else{
            if(bulls > 0) System.out.println(bulls + " bull(s)");
            if(bulls > 0 && cows > 0) System.out.println(cows + " and");
            if(cows > 0) System.out.println(cows + " cow(s)");
            System.out.println("The secret code is " + secret + ".");
        }

    }
}
