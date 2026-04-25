package project;

import project.*;

import java.util.ArrayList;
import java.util.Scanner;

class Main {
     static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

         int numPlayers;
         while (true) {
             System.out.println("Enter number of players:");

             if (scan.hasNextInt()) {
                 numPlayers = scan.nextInt();
                 scan.nextLine();

                 if (numPlayers > 0) {
                     break;
                 } else {
                     System.out.println("Number must be greater than 0");
                 }
             } else {
                 System.out.println("Invalid input Please enter a number");
                 scan.nextLine();
             }
         }

         ArrayList<Player> players = new ArrayList<>();

        for (int i = 0; i < numPlayers; i++) {
            System.out.println("Enter name for player " + (i + 1) + ":");
            String name = scan.nextLine();
            players.add(new Player(name));
        }

        int playAgain = 1;

        while (playAgain == 1) {

            for (Player p : players) {
                System.out.println("\n" + p.getName() + "'s turn");
                System.out.println("Choose level:\n1=Easy\n2=Medium\n3=Hard");
                int level = scan.nextInt();
                scan.nextLine();

                BaseGame g;

                if (level == 1) g = new Easy();
                else if (level == 2) g = new Medium();
                else if (level == 3) g = new Hard();
                else {
                    System.out.println("Invalid, defaulting to Easy.");
                    g = new Easy();
                }

                int score = g.play();
                System.out.println("Score: " + score);
                ScoreManager.writeScore(p.getName(), score);
            }

            System.out.println("\nPlay another round?\n1=yes\n0=no");
            playAgain = scan.nextInt();
            scan.nextLine();
        }

        // Print leaderboard
        ScoreManager.printLeaderboard();

        scan.close();
    }
}
