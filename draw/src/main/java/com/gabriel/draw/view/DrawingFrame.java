package com.gabriel.draw.view;

import com.gabriel.draw.controller.DrawingWindowController;
import com.gabriel.drawfx.ShapeMode;
import com.gabriel.drawfx.model.Drawing;
import com.gabriel.drawfx.service.AppService;

import javax.swing.*;
import java.awt.*;

public class DrawingFrame extends JFrame {


    public DrawingFrame(AppService appService){
        DrawingWindowController drawingWindowController = new DrawingWindowController(appService);
        this.addWindowListener(drawingWindowController);
        this.addWindowFocusListener(drawingWindowController);
        this.addWindowStateListener(drawingWindowController);

        DrawingView drawingView = new DrawingView(appService);
        this.getContentPane().add(drawingView, BorderLayout.CENTER);



        JPanel toolPanel = new JPanel();
        this.add(toolPanel, BorderLayout.NORTH);

        JButton lineBtn = new JButton("Line");
        JButton ellipseBtn = new JButton("Ellipse");
        JButton rectBtn = new JButton("Rectangle");

        toolPanel.add(lineBtn);
        toolPanel.add(ellipseBtn);
        toolPanel.add(rectBtn);

        lineBtn.addActionListener(e -> appService.setShapeMode(ShapeMode.Line));
        ellipseBtn.addActionListener(e -> appService.setShapeMode(ShapeMode.Ellipse));
        rectBtn.addActionListener(e -> appService.setShapeMode(ShapeMode.Rectangle));

    }
}
