/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paintproject;

/**
 *
 * @author HP
 */
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JPanel;
import javax.swing.*;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import java.util.ArrayList;
import java.util.ListIterator;
import javax.swing.JButton;

class MyPanel extends JPanel implements MouseListener, MouseMotionListener {

    // for debugging
    String str = "";
    String str2 = "";
    String str3 = "";

    boolean first = true;
    boolean drag = false;
    boolean fill = false;
    boolean dot = false;

    int x1;
    int y1;

    int x2;
    int y2;

    int x3;
    int y3;

    ArrayList<Shape> shapes = new ArrayList<>();
    ListIterator<Shape> shapesIterator;

    Color currColor = Color.BLACK;
    String currAction = "Rectangle";

    JCheckBox fillBox, dotBox;

    JButton recBtn, ovalBtn, lineBtn, penBtn;

    JButton erasBtn;
    JButton clearBtn, undoBtn;

    JButton redBtn, greenBtn, blueBtn;

    MyPanel() {

        this.addMouseListener(this);
        this.addMouseMotionListener(this);

        //------------------BUTTONS------------------
        recBtn = new JButton("Rectangle");
        this.add(recBtn);
        RecBtnListener recL = new RecBtnListener();
        recBtn.addActionListener(recL);

        ovalBtn = new JButton("Oval");
        this.add(ovalBtn);
        OvalBtnListener ovL = new OvalBtnListener();
        ovalBtn.addActionListener(ovL);

        lineBtn = new JButton("Line");
        this.add(lineBtn);
        LineBtnListener linL = new LineBtnListener();
        lineBtn.addActionListener(linL);

        fillBox = new JCheckBox("Fill");
        this.add(fillBox);
        FillBoxListener fillL = new FillBoxListener();
        fillBox.addActionListener(fillL);

        dotBox = new JCheckBox("Dot");
        this.add(dotBox);
        DotBoxListener dotL = new DotBoxListener();
        dotBox.addActionListener(dotL);

        penBtn = new JButton("Pen");
        this.add(penBtn);
        PenBtnListener penL = new PenBtnListener();
        penBtn.addActionListener(penL);

        erasBtn = new JButton("Eraser");
        this.add(erasBtn);
        ErasBtnListener erL = new ErasBtnListener();
        erasBtn.addActionListener(erL);

        clearBtn = new JButton("Clear");
        this.add(clearBtn);
        ClearBtnListener clL = new ClearBtnListener();
        clearBtn.addActionListener(clL);

        redBtn = new JButton("Red");
        this.add(redBtn);
        RedBtnListener redL = new RedBtnListener();
        redBtn.addActionListener(redL);

        greenBtn = new JButton("Green");
        this.add(greenBtn);
        GreenBtnListener greenL = new GreenBtnListener();
        greenBtn.addActionListener(greenL);

        blueBtn = new JButton("Blue");
        this.add(blueBtn);
        BlueBtnListener blueL = new BlueBtnListener();
        blueBtn.addActionListener(blueL);

        undoBtn = new JButton("Undo");
        this.add(undoBtn);
        UndoBtnListener undoL = new UndoBtnListener();
        undoBtn.addActionListener(undoL);

        //----------------END BUTTONS----------------
    }

    class UndoBtnListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            str2 = "Undo clicked ";
            currAction = "Undo";
            shapes.remove((shapes.size() - 1));
            repaint();
        }
    }

    class RecBtnListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            str2 = "Rectangle clicked ";
            currAction = "Rectangle";
        }
    }

    class OvalBtnListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            str2 = "Oval clicked ";
            currAction = "Oval";

        }
    }

    class LineBtnListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            str2 = "Line clicked ";
            currAction = "Line";
        }
    }

    class FillBoxListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            str2 = "Fill Box clicked ";
            fill = !fill;
        }
    }

    class DotBoxListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            str2 = "Dot Box clicked ";
            dot = !dot;
        }
    }

    class PenBtnListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            str2 = "Pen clicked ";
            currAction = "Pen";
        }
    }

    class ErasBtnListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            str2 = "Eraser clicked ";
            currAction = "Eraser";
        }
    }

    class ClearBtnListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            str2 = "Clear clicked ";
            if (shapes.size() > 0) {
                shapes.clear();
            }
            reset();
            repaint();
        }
    }

    class RedBtnListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            currColor = Color.RED;
        }
    }

    class GreenBtnListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            currColor = Color.GREEN;
        }
    }

    class BlueBtnListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            currColor = Color.BLUE;
        }
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        drag = true;
        str = "Mouse Dragged " + " x, y " + e.getX() + " " + e.getY();
        x2 = e.getX();
        y2 = e.getY();
        if ("Pen".equals(currAction)) {
            x2 = e.getX();
            y2 = e.getY();
            shapes.add(new Oval(x2, y2, 8, 8, currColor, true, false));
        } else if ("Eraser".equals(currAction)) {
            x2 = e.getX();
            y2 = e.getY();
            shapes.add(new Oval(x2, y2, 10, 10, Color.WHITE, true, false));
        }
        repaint();
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        str = "Mouse Moved " + " x, y " + e.getX() + " " + e.getY();
        repaint();

    }

    @Override
    public void mouseClicked(MouseEvent e) {
        str = "Mouse clicked " + " x, y " + e.getX() + " " + e.getY();

    }

    @Override
    public void mousePressed(MouseEvent e) {
        str = "Mouse pressed " + " x, y " + e.getX() + " " + e.getY();
        if (first == true) {
            x1 = e.getX();
            y1 = e.getY();
            x2 = x1;
            y2 = y1;
        }
        first = false;
        repaint();

    }

    @Override
    public void mouseReleased(MouseEvent e) {
        str = "Mouse released " + " x, y " + e.getX() + " " + e.getY();
        if (first == false) {
            x2 = e.getX();
            y2 = e.getY();
        }
        first = true;
        drag = false;
        switch (currAction) {
            case "Rectangle":
                shapes.add(new Rectangle(x1, y1, x2 - x1, y2 - y1, currColor, fill, dot));
                break;
            case "Oval":
                shapes.add(new Oval(x1, y1, x2 - x1, y2 - y1, currColor, fill, dot));
                break;
            case "Line":
                shapes.add(new Line(x1, y1, x2, y2, currColor, fill, dot));
                break;

        }
        if (shapesIterator.hasNext()) {
            str3 = "" + (shapesIterator.next().toString());
        }
        reset();
        repaint();

    }

    @Override
    public void mouseEntered(MouseEvent e) {
        str = "Mouse entered " + e.getX() + " " + e.getY();
    }

    @Override
    public void mouseExited(MouseEvent e) {
        str = "Mouse exited ";

    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        shapesIterator = shapes.listIterator();

        while (shapesIterator.hasNext()) {
            Shape next = shapesIterator.next();
            g.setColor(next.color);
            next.draw(g);
        }

        g.setColor(currColor);
        if (!first && drag) {
            switch (currAction) {
                case "Rectangle":
                    Shape.drawShape(g, new Rectangle(x1, y1, x2 - x1, y2 - y1, currColor, fill, dot));
                    break;
                case "Oval":
                    Shape.drawShape(g, new Oval(x1, y1, x2 - x1, y2 - y1, currColor, fill, dot));
                    break;
                case "Line":
                    Shape.drawShape(g, new Line(x1, y1, x2, y2, currColor, fill, dot));
                    break;
            }
        }
        // Also for debugging
//        g.drawString((x1 + " " + y1 + " " + x2 + " " + y2 + " " + this.getWidth() + " " + shapes.size()), 5, this.getHeight() - 5);
//        g.drawString("Mouse Debug " + str, 5, this.getHeight() - 20);
//        g.drawString("Buttons Debug " + str2, 5, this.getHeight() - 40);

    }

    public void reset() {
        this.x1 = 0;
        this.x2 = 0;
        this.y1 = 0;
        this.y2 = 0;
        this.first = true;
        this.drag = false;
        this.repaint();
    }
}
