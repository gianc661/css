package com.gabriel.draw.command;


import com.gabriel.drawfx.ShapeMode;
import com.gabriel.drawfx.command.Command;
import com.gabriel.drawfx.service.AppService;

public class SetShapeModeCommand implements Command {
    AppService appService;
    ShapeMode shapeMode;
    ShapeMode prevShapeMode;
    public SetShapeModeCommand(AppService appService, ShapeMode shapeMode){
        this.prevShapeMode = appService.getShapeMode();
        this.appService = appService;
        this.shapeMode = shapeMode;
    }

    @Override
    public void execute() {
        appService.setShapeMode(shapeMode);
    }

    @Override
    public void undo() {
        appService.setShapeMode(prevShapeMode);
    }

    @Override
    public void redo() {
        appService.setShapeMode(shapeMode);
    }
}
