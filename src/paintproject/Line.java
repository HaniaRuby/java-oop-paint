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
public class Line extends Shape {

    Stroke st;

    Line(int x, int y, int width, int height, Color color, boolean fill, boolean dot) {
        this.x = x;
        this.y = y;
        this.height = height;
        this.width = width;
        this.color = color;
        this.fill = fill;
        this.dot = dot;

    }

    @Override
    public void draw(Graphics g) {
        g.setColor(this.color);
        if (this.dot) {
            Graphics2D g2d = (Graphics2D) g;
            st = g2d.getStroke();

            float[] fa = {6, 6, 6};       // The dash pattern
            // Set Brush thickness (2)
            BasicStroke bs = new BasicStroke(2, BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL, 10, fa, 10);
            g2d.setStroke(bs);
            //gebto men stack overflow <3
            g.drawLine(this.x, this.y, this.width, this.height);
            g2d.setStroke(st);

        } else {
            g.drawLine(this.x, this.y, this.width, this.height);
        }

    }
}
