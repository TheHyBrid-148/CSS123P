package com.gabriel.draw.view;

import com.gabriel.draw.controller.DrawingWindowController;
import com.gabriel.drawfx.model.Drawing;
import com.gabriel.drawfx.service.AppService;
import com.gabriel.drawfx.ShapeMode;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;

import javax.swing.*;

public class DrawingFrame extends JFrame {


    public DrawingFrame(AppService appService){
        DrawingWindowController drawingWindowController = new DrawingWindowController(appService);
        this.addWindowListener(drawingWindowController);
        this.addWindowFocusListener(drawingWindowController);
        this.addWindowStateListener(drawingWindowController);

        DrawingView drawingView = new DrawingView(appService);
        this.getContentPane().add(drawingView);

        // Call the new method to add the menu bar
        this.createMenuBar(appService);
    }


    private void createMenuBar(AppService appService) {
        JMenuBar menuBar = new JMenuBar();
        JMenu shapeMenu = new JMenu("Shape");

        // Create menu items for each shape mode
        JMenuItem lineItem = new JMenuItem("Line");
        JMenuItem rectangleItem = new JMenuItem("Rectangle");
        JMenuItem ellipseItem = new JMenuItem("Ellipse");

        // Add an action listener to each menu item to change the shape mode
        lineItem.addActionListener(e -> appService.setShapeMode(ShapeMode.Line));
        rectangleItem.addActionListener(e -> appService.setShapeMode(ShapeMode.Rectangle));
        ellipseItem.addActionListener(e -> appService.setShapeMode(ShapeMode.Ellipse));

        // Add the menu items to the shape menu
        shapeMenu.add(lineItem);
        shapeMenu.add(rectangleItem);
        shapeMenu.add(ellipseItem);

        // Add the shape menu to the menu bar
        menuBar.add(shapeMenu);

        // Set the menu bar for the frame
        this.setJMenuBar(menuBar);
    }
}