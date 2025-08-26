package com.gabriel.draw.service;

import com.gabriel.draw.model.Ellipse;
import com.gabriel.drawfx.model.Shape;
import com.gabriel.drawfx.service.RendererService;

import java.awt.*;

public class EllipseRendererService implements RendererService {

    @Override
    public void render(Graphics g, Shape shape, boolean xor) {
        Ellipse ellipse = (Ellipse) shape;
        //  g.setColor(shape.getColor());
        g.setXORMode(shape.getColor());
        g.drawOval(Math.min(ellipse.getLocation().x, ellipse.getEnd().x), Math.min(ellipse.getLocation().y, ellipse.getEnd().y), Math.abs(ellipse.getEnd().x - ellipse.getLocation().x), Math.abs(ellipse.getEnd().y - ellipse.getLocation().y));
    }
}
