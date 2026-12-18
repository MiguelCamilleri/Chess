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

    //columns
    private final int a = 0, b = 1, c = 2, d = 3, e = 4, f = 5, g = 6, h = 7;
    //rows
    private final int r8 = 0, r7 = 1, r6 = 2, r5 = 3, r4 = 4, r3 = 5, r2 = 6, r1 = 7;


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
        for (int col = 0; col < 8; col++) {
            drawPiece(gx, pieces.blackPawn, col, 1);
            drawPiece(gx, pieces.whitePawn, col, 6);
        }

        // Draw rooks
        drawPiece(gx, pieces.blackRook, a, r8);
        drawPiece(gx, pieces.blackRook, h, r8);

        drawPiece(gx, pieces.whiteRook, a, r1);
        drawPiece(gx, pieces.whiteRook, h, r1);

        // Draw Bishops
        drawPiece(gx, pieces.blackBishop, c, r8);
        drawPiece(gx, pieces.blackBishop, f, r8);

        drawPiece(gx, pieces.whiteBishop, c, r1);
        drawPiece(gx, pieces.whiteBishop, f, r1);

        // Draw Knights
        drawPiece(gx, pieces.blackKnight, b, r8);
        drawPiece(gx, pieces.blackKnight, g, r8);

        drawPiece(gx, pieces.whiteKnight, b, r1);
        drawPiece(gx, pieces.whiteKnight, g, r1);
    }

    private void drawPiece(Graphics g, BufferedImage image, int col, int row) {

        int x = col * SQUARE_SIZE + (SQUARE_SIZE - PIECE_SIZE) / 2;
        int y = row * SQUARE_SIZE + (SQUARE_SIZE - PIECE_SIZE) / 2;

        g.drawImage(image, x, y, PIECE_SIZE, PIECE_SIZE, null);
    }
}
