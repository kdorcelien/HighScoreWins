package com.pluralsight;

import java.util.Scanner;

public class HighScoreWins {
    public static void main(String[] args) {
        Scanner Scores = new Scanner(System.in);
        // Home:Visitor|21:9

        System.out.println("Please enter a game score: ");
        String score = Scores.nextLine();

        String[] scorePipe = score.split("\\|");
        String[] teams = scorePipe[0].split("\\:");
        String team1 = teams[0];
        String team2 = teams[1];

        String[] scores = scorePipe[1].split("\\:");
        int score1 = Integer.parseInt(scores[0]);
        int score2 = Integer.parseInt(scores[1]);

        if (score1 > score2) {
            System.out.println("Winner: " + team1);
        } else if (score2 > score1) {
            System.out.println("Winner: " + team2);
            
        }
    }
}