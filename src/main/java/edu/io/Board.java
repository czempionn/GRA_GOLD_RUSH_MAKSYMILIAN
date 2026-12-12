package edu.io;

import edu.io.token.EmptyToken;
import edu.io.token.Token;

public class Board {
    public record Coords(int col, int row) {
    }

    private static final int DEFAULT_SIZE = 8;
    private final int size;
    private final Token[][] grid;

    public Board() {
        this(DEFAULT_SIZE);
    }

    public Board(int size) {
        this.size = size;
        this.grid = new Token[size][size];
        clean();
    }

    public int size() {
        return size;
    }

    public void clean() {
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                grid[col][row] = new EmptyToken();
            }
        }
    }

    public void placeToken(int col, int row, Token token) {
        grid[col][row] = token;
    }

    public Token peekToken(int col, int row) {
        return grid[col][row];
    }

    public Coords getAvailableSquare() {
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (grid[col][row] instanceof EmptyToken) {
                    return new Coords(col, row);
                }
            }
        }
        throw new IllegalStateException("Plansza jest pelna");
    }

    public void display() {
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                System.out.print(grid[col][row].label() + " ");
            }
            System.out.println();
        }
    }
}