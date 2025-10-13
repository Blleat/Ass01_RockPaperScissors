import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        String player1 = "";
        String player2 = "";
        String replay = "y";
        boolean done = false;


        do {


            do {

                System.out.print("Player 1 enter your move [R, P or S]: ");
                player1 = in.nextLine();

                done = true;


                if (player1.equalsIgnoreCase("R")) {

                    System.out.print("Player 2 enter your move [R, P or S]: ");
                    player2 = in.nextLine();

                    if (player2.equalsIgnoreCase("R")) {
                        System.out.println("Rock vs Rock it's a tie");
                    } else if (player2.equalsIgnoreCase("P")) {
                        System.out.println("Paper covers Rock, player 2 wins");
                    } else if (player2.equalsIgnoreCase("S")) {
                        System.out.println("Rock breaks Scissors, player 1 wins");
                    } else {
                        System.out.println("Player 2 please enter a correct value [R, P, or S]");
                        done = false;
                    }

                } else if (player1.equalsIgnoreCase("P")) {

                    System.out.print("Player 2 enter your move [R, P or S]: ");
                    player2 = in.nextLine();

                    if (player2.equalsIgnoreCase("R")) {
                        System.out.println("Paper covers Rock, player 1 wins");
                    } else if (player2.equalsIgnoreCase("P")) {
                        System.out.println("Paper vs Paper it's a tie");
                    } else if (player2.equalsIgnoreCase("S")) {
                        System.out.println("Scissors cuts Paper, player 2 wins");
                    } else {
                        System.out.println("Player 2 please enter a correct value [R, P, or S]");
                        done = false;
                    }

                } else if (player1.equalsIgnoreCase("S")) {

                    System.out.print("Player 2 enter your move [R, P or S]: ");
                    player2 = in.nextLine();

                    if (player2.equalsIgnoreCase("R")) {
                        System.out.println("Rock breaks Scissors, player 2 wins");
                    } else if (player2.equalsIgnoreCase("P")) {
                        System.out.println("Scissors cuts Paper, player 1 wins");
                    } else if (player2.equalsIgnoreCase("S")) {
                        System.out.println("Scissors vs Scissors it's a tie");
                    } else {
                        System.out.println("Player 2 please enter a correct value [R, P, or S]");
                        done = false;
                    }

                } else {
                    System.out.println("Player 1 please enter a correct value [R, P, or S]");
                    done = false;
                }

            }

            while (!done);

            System.out.print("Do you want to continue? [Y/N]: ");
            replay = in.nextLine();
        }
        while(replay.equalsIgnoreCase("y"));

    }

}