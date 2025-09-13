package com.gabriel.draw.view;

import com.gabriel.draw.controller.ActionController;
import com.gabriel.drawfx.ActionCommand;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;

public class DrawingToolBar extends JToolBar {
    ActionListener actionListener;
    private static JButton undoButton;
    private static JButton redoButton;
    private JButton lineButton;
    private JButton ellipseButton;
    private JButton rectButton;
    private JButton colorButton;
    private JButton colorFillButton;

    public DrawingToolBar(ActionListener actionListener){
        this.actionListener  = actionListener;
        setRollover(true);
        setFloatable(true);
        addButtons();

    }

    public static void enableUndo() {
        undoButton.setEnabled(true);
    }

    public static void disableUndo() {
        undoButton.setEnabled(false);
    }

    public static void enableRedo() {
        redoButton.setEnabled(true);
    }

    public static void disableRedo() {
        redoButton.setEnabled(false);
    }

    public void addButtons(){
        undoButton = makeNavigationButton("undo",
                ActionCommand.UNDO,
                "Undo",
                "Undo");
        undoButton.setEnabled(false);
        add(undoButton);

        redoButton = makeNavigationButton("redo",
                ActionCommand.REDO,
                "Redo",
                "Redo");
        redoButton.setEnabled(false);
        add(redoButton);

        lineButton = makeNavigationButton("line",
                ActionCommand.LINE,
                "Line",
                "Line");
        lineButton.setEnabled(true);
        add(lineButton);

        ellipseButton = makeNavigationButton("ellipse",
                ActionCommand.ELLIPSE,
                "Ellipse",
                "Ellipse");
        ellipseButton.setEnabled(true);
        add(ellipseButton);

        rectButton = makeNavigationButton("rectangle",
                ActionCommand.RECT,
                "Rectangle",
                "Rectangle");
        rectButton.setEnabled(true);
        add(rectButton);

        colorButton = makeNavigationButton("color",
                ActionCommand.SETCOLOR,
                "Color Chooser",
                "Color");
        colorButton.setEnabled(true);
        add(colorButton);

        colorFillButton = makeNavigationButton("colorFill",
                ActionCommand.SETFILL,
                "Color Fill Chooser",
                "Fill");
        colorFillButton.setEnabled(true);
        add(colorFillButton);

    }

    protected JButton makeNavigationButton(String imageName,
                                           String actionCommand,
                                           String toolTipText,
                                           String altText){
        JButton button = new JButton();
        button.setActionCommand(actionCommand);
        button.setToolTipText(toolTipText);
        button.addActionListener(actionListener);

        String imgLocation = "/images/"
                + imageName
                + ".png";
        URL imageURL = DrawingToolBar.class.getResource(imgLocation);

        if (imageURL != null){
            ImageIcon originalIcon = new ImageIcon(imageURL);
            Image scaledImage = originalIcon.getImage()
                    .getScaledInstance(24, 24, Image.SCALE_SMOOTH);

            button.setIcon(new ImageIcon(scaledImage, altText));
        } else {
            button.setText(altText);
            System.err.println("Resource not found " + imageName);
        }

        return button;
    }
}
