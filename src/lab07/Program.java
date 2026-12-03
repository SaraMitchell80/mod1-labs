package lab07;

import java.awt.Color;
import java.awt.Point;
import java.util.ArrayList;

public class Program {

	public static void main(String[] args) {
		Rectangle rect = new Rectangle(Color.RED, new Point(10, 20), 5.0, 4.0);
		Circle circle = new Circle(Color.BLUE, new Point(30, 40), 3.0);
		Sphere sphere = new Sphere(Color.GREEN, new Point(50, 60), 3.0);
		
		System.out.println(rect.getCharacteristics());
		circle.printCharacteristics();
		sphere.printCharacteristics();
		
		ArrayList<Shape> shapes = new ArrayList<>();
		shapes.add(rect);
		shapes.add(circle);
		shapes.add(sphere);
		
		System.out.println("\n--- Shapes in ArrayList ---");
		for (Shape s : shapes) {
			System.out.println("Colour: " + s.getColour() + " | Position: (" + s.getPosition().x + ", "
					+ s.getPosition().y + ")");
		}

	}

}
