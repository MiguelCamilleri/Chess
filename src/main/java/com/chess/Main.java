
package com.chess;

import com.chess.gui.BoardPanel;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame window = new JFrame("Chess");

            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            window.add(new BoardPanel());

            window.pack();
            window.setLocationRelativeTo(null);
            window.setResizable(false);

            window.setVisible(true);

        });
    }
}
