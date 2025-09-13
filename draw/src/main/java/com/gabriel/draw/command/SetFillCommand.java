package com.gabriel.draw.command;

import com.gabriel.drawfx.command.Command;
import com.gabriel.drawfx.service.AppService;

import java.awt.*;

public class SetFillCommand implements Command {
    AppService appService;
    Color color;
    Color prevColor;
    public SetFillCommand(AppService appService, Color color){
        this.prevColor = appService.getFill();
        this.appService = appService;
        this.color = color;
    }

    @Override
    public void execute() {
        appService.setFill(color);
    }

    @Override
    public void undo() {
        appService.setFill(prevColor);
    }

    @Override
    public void redo() {
        appService.setFill(color);
    }
}