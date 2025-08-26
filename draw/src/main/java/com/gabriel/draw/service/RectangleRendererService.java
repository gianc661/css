package com.gabriel.draw.service;

import com.gabriel.draw.model.Rectangle;
import com.gabriel.drawfx.model.Shape;
import com.gabriel.drawfx.service.RendererService;
import java.awt.*;

public class RectangleRendererService implements RendererService{
    @Override
    public void render(Graphics g, Shape shape, boolean xor) {
        Rectangle rect = (Rectangle) shape;
        //g.setColor(shape.getColor());
        g.setXORMode(shape.getColor());
        g.drawRect(Math.min(rect.getLocation().x, rect.getEnd().x), Math.min(rect.getLocation().y, rect.getEnd().y), Math.abs(rect.getEnd().x - rect.getLocation().x), Math.abs(rect.getEnd().y - rect.getLocation().y));
    }
}
