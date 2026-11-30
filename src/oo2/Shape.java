package oo2;

import java.awt.Color;

public class Shape {
	public int x, y, w, h;
	private int dirX, dirY;
	public static int worldW;
	public static int worldH;
	
	
	public static void setWorld(int w, int h) {
		worldW = w;
		worldH = h;
	}
	
	private ShapeType shapeType;
	private Color colour;
	
	public Shape(int x, int y, int w, int h, int dirX, int dirY, ShapeType shapeType, Color colour) {
		this.x = x;
		this.y = y;
		this.w = w;
		this.h = h;
		this.dirX = dirX;
		this.dirY = dirY;
		this.shapeType = shapeType;
		this.colour = colour;
	}

	public Shape(int x, int y, int w, int h) {
		this(x, y, w, h, 1, 1, ShapeType.Oval, Color.BLACK);
	}
		
	public ShapeType getShapeType() {
		return shapeType;
	}
	
	
	public Color getColour() {
		return colour;
	}

	public void move() {
		x += dirX;
		y += dirY;

		if (x < 0) {
			x = 0;
			dirX = -dirX;
		}
		if (y < 0) {
			y = 0;
			dirY = -dirY;
		}
		if (x > Shape.worldW - w) {
			x = Shape.worldW - w;
			dirX = -dirX;
		}
		if (y > Shape.worldH - h) {
			y = Shape.worldH - h;
			dirY = -dirY;
		}
	}
}