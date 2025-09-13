package com.gabriel.draw.service;

import com.gabriel.draw.model.Rectangle;
import com.gabriel.drawfx.model.Shape;
import com.gabriel.drawfx.service.RendererService;

import java.awt.*;

public class RectangleRendererService implements RendererService {
    @Override
    public void render(Graphics g, Shape shape, boolean xor) {
        Rectangle line = (Rectangle) shape;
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
        int x = shape.getLocation().x;
        int y = shape.getLocation().y;
        int width = shape.getEnd().x-shape.getLocation().x;
        int height = shape.getEnd().y-shape.getLocation().y;
        if(width < 0) {
            x = shape.getEnd().x;
            width = -width;
        }
        if(height < 0) {
            y = shape.getEnd().y ;
            height = -height;
        }
        g.drawRect(x, y, width, height);
        if (shape.getFill() == null) {
            return;
        }
        else {
            g.setColor(shape.getFill());
            g.fillRect(x, y, width, height);
        }
    }
}
