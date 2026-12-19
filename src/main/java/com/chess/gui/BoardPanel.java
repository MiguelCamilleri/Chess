package com.chess.gui;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

public class BoardPanel extends JPanel {

    private static final int BOARD_SIZE = 512;
    private static final int SQUARE_SIZE = 64;
    private static final int PIECE_SIZE = 50;


    private BufferedImage boardImage;
    private PieceImages pieces;

    public BoardPanel() {

        setPreferredSize(new Dimension(BOARD_SIZE, BOARD_SIZE));

        try {
            URL resource = getClass().getResource("/images/board.png");

            if (resource == null) {
                throw new IllegalStateException("Missing board.png");
            }

            boardImage = ImageIO.read(resource);

        } catch (IOException e) {
            throw new RuntimeException("Could not load board image.", e);
        }

        pieces = new PieceImages();
    }

    @Override
    protected void paintComponent(Graphics gx) {

        super.paintComponent(gx);

        gx.drawImage(boardImage, 0, 0, null);

        // Draw pawns
        for (char col = 'a'; col <= 'h'; col++) {
            drawPiece(gx, pieces.blackPawn, col + "7");
            drawPiece(gx, pieces.whitePawn, col + "2");
        }

        // Draw rooks
        drawPiece(gx, pieces.blackRook1, "a8");
        drawPiece(gx, pieces.blackRook2, "h8");

        drawPiece(gx, pieces.whiteRook1, "a1");
        drawPiece(gx, pieces.whiteRook2, "h1");

        // Draw bishops
        drawPiece(gx, pieces.blackBishop1, "c8");
        drawPiece(gx, pieces.blackBishop2, "f8");

        drawPiece(gx, pieces.whiteBishop1, "c1");
        drawPiece(gx, pieces.whiteBishop2, "f1");

        // Draw knights
        drawPiece(gx, pieces.blackKnight1, "b8");
        drawPiece(gx, pieces.blackKnight2, "g8");

        drawPiece(gx, pieces.whiteKnight1, "b1");
        drawPiece(gx, pieces.whiteKnight2, "g1");

        // Draw Queens
        drawPiece(gx, pieces.whiteQueen, "d1");
        drawPiece(gx, pieces.blackQueen, "d8");

        // Draw Kings
        drawPiece(gx, pieces.whiteKing, "e1");
        drawPiece(gx, pieces.blackKing, "e8");
    }

    private void drawPiece(Graphics g, BufferedImage image, String position) {

        int col = position.charAt(0) - 'a';
        int row = 8 - Character.getNumericValue(position.charAt(1));

        int x = col * SQUARE_SIZE + (SQUARE_SIZE - PIECE_SIZE) / 2;
        int y = row * SQUARE_SIZE + (SQUARE_SIZE - PIECE_SIZE) / 2;

        g.drawImage(image, x, y, PIECE_SIZE, PIECE_SIZE, null);
    }
}
