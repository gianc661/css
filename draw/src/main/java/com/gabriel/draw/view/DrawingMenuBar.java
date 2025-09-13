package com.gabriel.draw.view;

import com.gabriel.drawfx.ActionCommand;
import com.gabriel.drawfx.ShapeMode;
import com.gabriel.drawfx.service.AppService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;

public class DrawingMenuBar extends JMenuBar {

    private final JMenuItem lineMenuItem = new JMenuItem("Line");
    private final JMenuItem rectangleMenuItem = new JMenuItem("Rectangle");
    private final JMenuItem ellipseMenuItem = new JMenuItem("Ellipse");

    private final static JMenuItem undoMenuItem = new JMenuItem("Umdo");
    private final static JMenuItem redoMenuItem = new JMenuItem("Redo");
    private final JMenuItem colorMenuItem = new JMenuItem("Color");
    private final JMenuItem fillMenuItem = new JMenuItem("Color Fill");

    public DrawingMenuBar( ActionListener actionListener ){
        super();
         JMenu editMenu = new JMenu("Edit");
        editMenu.setMnemonic(KeyEvent.VK_E);
        add(editMenu);
        undoMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Z, InputEvent.CTRL_DOWN_MASK));
        undoMenuItem.addActionListener(actionListener);
        undoMenuItem.setActionCommand(ActionCommand.UNDO);
        undoMenuItem.setEnabled(false);
        editMenu.add(undoMenuItem);

        redoMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Z, InputEvent.CTRL_DOWN_MASK | InputEvent.SHIFT_DOWN_MASK));;
        redoMenuItem.addActionListener(actionListener);
        redoMenuItem.setActionCommand(ActionCommand.REDO);
        redoMenuItem.setEnabled(false);
        editMenu.add(redoMenuItem);

        JMenu drawMenu = new JMenu("Draw");
        drawMenu.setMnemonic(KeyEvent.VK_D);
        editMenu.add(drawMenu);
        drawMenu.add(lineMenuItem);
        lineMenuItem.setActionCommand(ActionCommand.LINE);
        lineMenuItem.addActionListener(actionListener);
        lineMenuItem.setActionCommand(ActionCommand.LINE);
        drawMenu.add(rectangleMenuItem);
        rectangleMenuItem.addActionListener(actionListener);
        rectangleMenuItem.setActionCommand(ActionCommand.RECT);
        drawMenu.add(ellipseMenuItem);
        ellipseMenuItem.addActionListener(actionListener);
        ellipseMenuItem.setActionCommand(ActionCommand.ELLIPSE);

        JMenu propMenu = new JMenu("Properties");
        propMenu.setMnemonic(KeyEvent.VK_P);
        propMenu.add(colorMenuItem);
        propMenu.add(fillMenuItem);
        this.add(propMenu);
        colorMenuItem.addActionListener(actionListener);
        colorMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_C, InputEvent.CTRL_DOWN_MASK | InputEvent.SHIFT_DOWN_MASK));
        colorMenuItem.setActionCommand(ActionCommand.SETCOLOR);
        fillMenuItem.addActionListener(actionListener);
        fillMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F, InputEvent.CTRL_DOWN_MASK | InputEvent.SHIFT_DOWN_MASK));
        fillMenuItem.setActionCommand(ActionCommand.SETFILL);
    }

    public static void disableMenuUndo() {
        undoMenuItem.setEnabled(false);
    }

    public static void enableMenuUndo() {
        undoMenuItem.setEnabled(true);
    }

    public static void disableMenuRedo() {
        redoMenuItem.setEnabled(false);
    }

    public static void enableMenuRedo() {
        redoMenuItem.setEnabled(true);
    }
}

