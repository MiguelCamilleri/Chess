package com.chess.gui;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class PieceImages {

    public BufferedImage whitePawn;
    public BufferedImage blackPawn;
    public BufferedImage whiteRook;
    public BufferedImage blackRook;
    public BufferedImage whiteBishop;
    public BufferedImage blackBishop;
    public BufferedImage whiteKnight;
    public BufferedImage blackKnight;

    public PieceImages() {

        try {
            whitePawn = ImageIO.read(getClass().getResource("/images/pieces/WhitePawn.png"));
            blackPawn = ImageIO.read(getClass().getResource("/images/pieces/BlackPawn.png"));

            whiteRook = ImageIO.read(getClass().getResource("/images/pieces/WhiteRook.png"));
            blackRook = ImageIO.read(getClass().getResource("/images/pieces/BlackRook.png"));

            whiteBishop = ImageIO.read(getClass().getResource("/images/pieces/WhiteBishop.png"));
            blackBishop = ImageIO.read(getClass().getResource("/images/pieces/BlackBishop.png"));

            whiteKnight = ImageIO.read(getClass().getResource("/images/pieces/WhiteKnight.png"));
            blackKnight = ImageIO.read(getClass().getResource("/images/pieces/BlackKnight.png"));

        } catch (IOException e) {
            throw new RuntimeException("Could not load chess piece images.", e);
        }
    }
}