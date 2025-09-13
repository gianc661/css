package com.gabriel.draw.service;

import com.gabriel.draw.model.Line;
import com.gabriel.drawfx.service.RendererService;
import com.gabriel.drawfx.model.Shape;

import java.awt.*;


public class LineRendererService implements RendererService {

    @Override
    public void render(Graphics g, Shape shape, boolean xor) {
        Line line = (Line) shape;
        Color xc = shape.getColor();
        int r = xc.getRed() ^ 0xFF;
        int gr = xc.getGreen() ^ 0xFF;
        int b = xc.getBlue() ^ 0xFF;
        Color xorColor = new Color (r, gr, b);
        if (xor) {
            g.setXORMode(xorColor);
        }
        else {
            g.setColor(shape.getColor());
        }
        g.drawLine(line.getLocation().x, line.getLocation().y, line.getEnd().x, line.getEnd().y);
    }
}