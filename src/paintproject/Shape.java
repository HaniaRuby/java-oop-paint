/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paintproject;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Stroke;

/**
 *
 * @author HP
 */
public abstract class Shape {

    Color color;
    int x;
    int y;
    int width;
    int height;
    boolean fill;
    boolean dot;

    public abstract void draw(Graphics g);

    public static void drawShape(Graphics g, Shape s
    ) {
        s.draw(g);
    }

}
