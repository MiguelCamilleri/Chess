package com.chess.gui;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class PieceImages {

    public BufferedImage whitePawn;
    public BufferedImage blackPawn;
    public BufferedImage whiteRook1, whiteRook2;
    public BufferedImage blackRook1, blackRook2;
    public BufferedImage whiteBishop1, whiteBishop2;
    public BufferedImage blackBishop1, blackBishop2;
    public BufferedImage whiteKnight1, whiteKnight2;
    public BufferedImage blackKnight1, blackKnight2;
    public BufferedImage blackQueen, whiteQueen;
    public BufferedImage blackKing, whiteKing;

    public PieceImages() {

        try {
            whitePawn = ImageIO.read(getClass().getResource("/images/pieces/WhitePawn.png"));
            blackPawn = ImageIO.read(getClass().getResource("/images/pieces/BlackPawn.png"));

            whiteRook1 = ImageIO.read(getClass().getResource("/images/pieces/WhiteRook.png"));
            whiteRook2 = ImageIO.read(getClass().getResource("/images/pieces/WhiteRook.png"));
            blackRook1 = ImageIO.read(getClass().getResource("/images/pieces/BlackRook.png"));
            blackRook2 = ImageIO.read(getClass().getResource("/images/pieces/BlackRook.png"));

            whiteBishop1 = ImageIO.read(getClass().getResource("/images/pieces/WhiteBishop.png"));
            whiteBishop2 = ImageIO.read(getClass().getResource("/images/pieces/WhiteBishop.png"));
            blackBishop1 = ImageIO.read(getClass().getResource("/images/pieces/BlackBishop.png"));
            blackBishop2 = ImageIO.read(getClass().getResource("/images/pieces/BlackBishop.png"));

            whiteKnight1 = ImageIO.read(getClass().getResource("/images/pieces/WhiteKnight.png"));
            whiteKnight2 = ImageIO.read(getClass().getResource("/images/pieces/WhiteKnight.png"));
            blackKnight1 = ImageIO.read(getClass().getResource("/images/pieces/BlackKnight.png"));
            blackKnight2 = ImageIO.read(getClass().getResource("/images/pieces/BlackKnight.png"));

            whiteKing = ImageIO.read(getClass().getResource("/images/pieces/WhiteKing.png"));
            blackKing = ImageIO.read(getClass().getResource("/images/pieces/BlackKing.png"));

            whiteQueen = ImageIO.read(getClass().getResource("/images/pieces/WhiteQueen.png"));
            blackQueen = ImageIO.read(getClass().getResource("/images/pieces/BlackQueen.png"));

        } catch (IOException e) {
            throw new RuntimeException("Could not load chess piece images.", e);
        }
    }
}