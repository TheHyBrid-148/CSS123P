package com.gabriel.draw.model;

import com.gabriel.drawfx.model.Shape;
import com.gabriel.draw.service.RectangleRendererService;
import lombok.Data;
import java.awt.*;

@Data
public class Rectangle extends Shape {
    private int width;
    private int height;

    public Rectangle(Point start, int width, int height){
        super(start);
        this.width = width;
        this.height = height;
        this.setColor(Color.GREEN); // Choose a different color for testing
        this.setRendererService(new RectangleRendererService());
    }
}
