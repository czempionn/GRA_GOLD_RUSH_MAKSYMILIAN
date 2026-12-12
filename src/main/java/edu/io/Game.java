package edu.io;

import edu.io.token.GoldToken;
import edu.io.token.PlayerToken;
import edu.io.token.PyriteToken;

import java.util.Scanner;

public class Game {
    private final Board board;
    private Player player;

    public Game() {
        this.board = new Board();
    }

    public void join(Player player) {
        this.player = player;
        PlayerToken token = new PlayerToken(player, board);
        player.assignToken(token);
    }

    public void start() {
        // Przykładowe rozstawienie złota i pirytu na start rozgrywki
        Board.Coords goldPos = board.getAvailableSquare();
        board.placeToken(goldPos.col(), goldPos.row(), new GoldToken(2.5));

        Board.Coords pyritePos = board.getAvailableSquare();
        board.placeToken(pyritePos.col(), pyritePos.row(), new PyriteToken());

        Scanner scanner = new Scanner(System.in);
        while (true) {
            board.display();
            System.out.println("Gold: " + player.gold() + " oz");
            System.out.print("Move (W/A/S/D, Q to quit): ");
            String input = scanner.nextLine().trim().toUpperCase();

            if (input.equals("Q")) {
                break;
            }

            PlayerToken.Move move = switch (input) {
                case "W" -> PlayerToken.Move.UP;
                case "S" -> PlayerToken.Move.DOWN;
                case "A" -> PlayerToken.Move.LEFT;
                case "D" -> PlayerToken.Move.RIGHT;
                default -> PlayerToken.Move.NONE;
            };

            try {
                player.token().move(move);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid move: " + e.getMessage());
            }
        }
    }
}