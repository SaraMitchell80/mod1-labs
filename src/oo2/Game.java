package oo2;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.Timer;
import javax.swing.*;

public class Game extends Canvas {
	public static void main(String[] args) {
		new Game();
	}

	ArrayList<Shape> balls = new ArrayList<>();

	Game() {
		balls.add(new Shape(10, 20, 30, 30, 2, 3, ShapeType.Rectangle, Color.CYAN));
		balls.add(new Shape(50, 80, 40, 40, 3, 2, ShapeType.Oval, Color.MAGENTA));
		balls.add(new Shape(120, 40, 25, 25, 2, 2, ShapeType.RoundRectangle, Color.ORANGE));

		JFrame frame = new JFrame();
		this.setSize(400, 400);
		frame.add(this);
		frame.pack();
		frame.setVisible(true);
		
		Shape.setWorld(380,200);

		Timer t = new Timer();
		TimerTask tt = new TimerTask() {
			@Override
			public void run() {
				draw();
			}
		};
		t.schedule(tt, 0, 50);

		frame.addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				t.cancel();
				tt.cancel();
			}
		});
	}

	public void draw() {
		for (Shape b : balls) {
			b.move();
		}
		this.repaint();
	}

	public void paint(Graphics g) {
		g.setColor(Color.BLUE);
		g.fillRect(0, 0, Shape.worldW, Shape.worldH);

		for (Shape b : balls) {
			g.setColor(b.getColour());
			switch (b.getShapeType()) {
			case Rectangle:
				g.fillRect(b.x, b.y, b.w, b.h);
				break;
			case ThreeDRectangle:
				g.fill3DRect(b.x, b.y, b.w, b.h, true);
				break;
			case RoundRectangle:
				g.fillRoundRect(b.x, b.y, b.w, b.h, 15, 15);
				break;
			case Oval:
				g.fillOval(b.x, b.y, b.w, b.h);
				break;
			case Arc:
				g.fillArc(b.x, b.y, b.w, b.h, 0, 180);
				break;
			}
		}
	}
}