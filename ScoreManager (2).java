package project;

import java.io.*;
import java.util.*;

public class ScoreManager {

    private static final String FILE_NAME = "Score.txt";
        File file = new File(FILE_NAME);


    // Write a score to file
    public static void writeScore(String playerName, int score) {
        try (FileWriter writer = new FileWriter(FILE_NAME, true)) {
            writer.write(playerName + " " + score + "\n");
        }
        catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    // Read all scores and return a sorted list
    public static List<ScoreEntry> readScores() {
        List<ScoreEntry> scores = new ArrayList<>();

        try (Scanner reader = new Scanner(new File(FILE_NAME))) {
            while (reader.hasNextLine()) {
                String line = reader.nextLine();

                String[] parts = line.split(" ");
                    String name = "";

                    for (int i = 0; i < parts.length - 1; i++) {
                        name += parts[i] + " ";
                    }

                    int score = Integer.parseInt(parts[parts.length - 1]);
                    scores.add(new ScoreEntry(name, score));
            }
        } catch (FileNotFoundException e) {
            System.out.println("Score file not found.");
        }

        // Sort descending by score
        scores.sort((a, b) -> Integer.compare(b.score, a.score));

        return scores;
    }

    // Print top leaderboard
    public static void printLeaderboard() {
        List<ScoreEntry> scores = readScores();
        int rank = 1;

        System.out.println("\n==== Leaderboard (Highest First) ====");
        for (ScoreEntry s : scores) {
            System.out.println(rank + ". " + s.name + " — " + s.score);
            rank++;
        }
        System.out.println("====================================\n");
    }
}
