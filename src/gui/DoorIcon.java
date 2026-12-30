package gui;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.Icon;

/** A small cartoon "open door" picture, drawn in Java (32 x 32 like the avatar). */
public class DoorIcon implements Icon {

    @Override
    public int getIconWidth() {
        return 32;
    }

    @Override
    public int getIconHeight() {
        return 32;
    }

    @Override
    public void paintIcon(Component c, Graphics graphics, int x, int y) {
        Graphics2D g = (Graphics2D) graphics.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
        g.translate(x, y);

        Color outline = new Color(30, 30, 40);
        g.setStroke(new BasicStroke(1.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        // round background
        g.setColor(new Color(232, 240, 253));
        g.fillOval(1, 1, 30, 30);
        g.setColor(outline);
        g.drawOval(1, 1, 30, 30);

        // doorway
        g.setColor(new Color(90, 75, 150));
        g.fillRect(9, 7, 13, 18);
        g.setColor(outline);
        g.drawRect(9, 7, 13, 18);

        // door swung open
        int[] doorX = {9, 18, 18, 9};
        int[] doorY = {7, 10, 28, 25};
        g.setColor(new Color(242, 145, 13));
        g.fillPolygon(doorX, doorY, 4);
        g.setColor(outline);
        g.drawPolygon(doorX, doorY, 4);

        // handle
        g.setColor(new Color(255, 214, 90));
        g.fillOval(14, 17, 3, 3);

        g.dispose();
    }
}
