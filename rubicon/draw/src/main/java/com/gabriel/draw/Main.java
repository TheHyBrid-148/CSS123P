package com.gabriel.draw;

import com.gabriel.draw.service.DrawingAppService;
import com.gabriel.draw.view.DrawingFrame;
import com.gabriel.drawfx.ShapeMode;
import com.gabriel.drawfx.service.AppService;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        AppService appService = new DrawingAppService();

        // Set the initial shape mode here
        appService.setShapeMode(ShapeMode.Line);

        DrawingFrame drawingFrame = new DrawingFrame(appService);
        drawingFrame.setVisible(true);
        drawingFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        drawingFrame.setSize(500,500);
    }
}