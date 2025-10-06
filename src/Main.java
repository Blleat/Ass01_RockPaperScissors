import java.util.Scanner;

public class Main {

    static void main() {

        Scanner in = new Scanner(System.in);
        String player1 = "";
        String player2 = "";
        String replay = "y";



        while(replay.equals("y")){

            System.out.print("Player 1 enter your move [R, P or S]: ");
            player1 = in.next();
            System.out.print("Player 2 enter your move [R, P or S]: ");
            player2 = in.next();


            if (player1.equalsIgnoreCase("R")) {

                if (player2.equalsIgnoreCase("R")) {
                    System.out.println("Rock vs Rock it's a tie");
                }
                else if (player2.equalsIgnoreCase("P")) {
                    System.out.println("Paper covers Rock, player 2 wins");
                }
                else if (player2.equalsIgnoreCase("S")) {
                    System.out.println("Rock breaks Scissors, player 1 wins");
                }
                else {
                    System.out.println("Please enter a correct value [R, P, or S]");
                }

            }

            else if (player1.equalsIgnoreCase("P")) {

                if (player2.equalsIgnoreCase("R")) {
                    System.out.println("Paper covers Rock, player 1 wins");
                }
                else if (player2.equalsIgnoreCase("P")) {
                    System.out.println("Paper vs Paper it's a tie");
                }
                else if (player2.equalsIgnoreCase("S")) {
                    System.out.println("Scissors cuts Paper, player 2 wins");
                }
                else {
                    System.out.println("Please enter a correct value [R, P, or S]");
                }

            }

            else if (player1.equalsIgnoreCase("S")) {

                if (player2.equalsIgnoreCase("R")) {
                    System.out.println("Rock breaks Scissors, player 2 wins");
                }
                else if (player2.equalsIgnoreCase("P")) {
                    System.out.println("Scissors cuts Paper, player 1 wins");
                }
                else if (player2.equalsIgnoreCase("S")) {
                    System.out.println("Scissors vs Scissors it's a tie");
                }
                else {
                    System.out.println("Please enter a correct value [R, P, or S]");
                }

            }
            else {

                System.out.println("Please enter a correct value [R, P, or S]");
            }

            System.out.print("Do you want to continue?[y/n] ");
            replay = in.next();

        }
    }

}