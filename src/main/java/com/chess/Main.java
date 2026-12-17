package com.chess;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Hello");

        SwingUtilities.invokeLater(() -> {

            JFrame window = new JFrame("Chess");

            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            window.setSize(900, 900);
            window.setLocationRelativeTo(null);
            window.setResizable(false);

            window.setVisible(true);

        });

        }
    }
