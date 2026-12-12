package edu.io.token;

import edu.io.Board;
import edu.io.Player;

public class PlayerToken extends Token {
    public enum Move {
        NONE, UP, DOWN, LEFT, RIGHT
    }

    private final Player player;
    private final Board board;
    private int col;
    private int row;

    public PlayerToken(Player player, Board board) {
        super(Label.PLAYER_TOKEN_LABEL);
        this.player = player;
        this.board = board;

        Board.Coords coords = board.getAvailableSquare();
        this.col = coords.col();
        this.row = coords.row();
        board.placeToken(col, row, this);
    }

    public Board.Coords pos() {
        return new Board.Coords(col, row);
    }

    public void move(Move dir) {
        int newCol = col;
        int newRow = row;

        switch (dir) {
            case UP -> newRow -= 1;
            case DOWN -> newRow += 1;
            case LEFT -> newCol -= 1;
            case RIGHT -> newCol += 1;
            case NONE -> {
                return;
            }
        }

        if (newCol < 0 || newCol >= board.size() || newRow < 0 || newRow >= board.size()) {
            throw new IllegalArgumentException("Cannot move outside the board");
        }

        Token targetToken = board.peekToken(newCol, newRow);
        player.interactWithToken(targetToken);

        board.placeToken(col, row, new EmptyToken());
        col = newCol;
        row = newRow;
        board.placeToken(col, row, this);
    }
}