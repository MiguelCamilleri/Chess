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
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        g.drawImage(boardImage, 0, 0, null);

        // Draw pawns
        for (int col = 0; col < 8; col++) {
            drawPiece(g, pieces.blackPawn, col, 1);
            drawPiece(g, pieces.whitePawn, col, 6);
        }

        // Draw rooks
        drawPiece(g, pieces.blackRook, 0, 0);
        drawPiece(g, pieces.blackRook, 7, 0);

        drawPiece(g, pieces.whiteRook, 0, 7);
        drawPiece(g, pieces.whiteRook, 7, 7);

        // Draw Bishops
        drawPiece(g, pieces.blackBishop, 2, 0);
        drawPiece(g, pieces.blackBishop, 5, 0);

        drawPiece(g, pieces.whiteBishop, 2, 7);
        drawPiece(g, pieces.whiteBishop, 5, 7);
    }

    private void drawPiece(Graphics g, BufferedImage image, int col, int row) {

        int x = col * SQUARE_SIZE + (SQUARE_SIZE - PIECE_SIZE) / 2;
        int y = row * SQUARE_SIZE + (SQUARE_SIZE - PIECE_SIZE) / 2;

        g.drawImage(image, x, y, PIECE_SIZE, PIECE_SIZE, null);
    }
}
