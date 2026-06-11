/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paintproject;

import java.awt.Color;
import javax.swing.JFrame;

/**
 *
 * @author HP
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        JFrame f = new JFrame();
//        f.setBackground(Color.YELLOW);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        MyPanel p = new MyPanel();
        f.setContentPane(p);
        f.getContentPane().setBackground(Color.WHITE);
        f.setTitle("Lines");
        f.setSize(1100, 700);
        f.setVisible(true);

    }

}
