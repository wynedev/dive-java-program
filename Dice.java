import java.util.Random;
import java.util.Scanner;

public class Dice {
    public static void main(String[] args){

        int diceAmm;
        int total = 0;

        Scanner scan = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("Enter amount of dice to roll: ");
        diceAmm = scan.nextInt();

        if(!(diceAmm < 0)) {
            int Intotal = 0;

            for (int i = 0; i < diceAmm; i++) {
                Intotal = rand.nextInt(1, 7);
                System.out.println("Dice #" + (i + 1) + " rolled: " + Intotal);
                printRoll(Intotal);
                System.out.println("Rolling dice...");

                total += Intotal;
            }
            System.out.println("Total is " + total);

        }else{
            System.out.println("Dice cannot be rolled...");
        }
        scan.close();
    }
    static void printRoll(int rolls){
        String[] dices = {
                """
                ---------
               |         |
               |    0    |
               |         |
                ---------
               """,
                """
                ---------
               |    0    |
               |         |
               |    0    |
                ---------
               """,
                """
                ---------
               |    0    |
               |    0    |
               |    0    |
                ---------
               """,
                """
                ---------
               |  0   0  |
               |         |
               |  0   0  |
                ---------
               """,
                """
                ---------
               |  0   0  |
               |    0    |
               |  0   0  |
                ---------
               """,
                """
                ---------
               |  0 0 0  |
               |         |
               |  0 0 0  |
                ---------
               """
        };
        System.out.print(dices[rolls - 1]);
    }
}
