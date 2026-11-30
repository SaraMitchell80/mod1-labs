package lab003;

import java.util.Random;

public class Program {

	public static void main(String[] args) {
			Vehicle[] vehicles = {
				new Vehicle(0, 1),
				new Vehicle(0, 2),
				new Vehicle(0, 3)
			};

			Random rand = new Random();
	
	boolean raceFinished = false;
	while (!raceFinished) {
		for (Vehicle v : vehicles) {
			int n = rand.nextInt(10) + 1;
			v.accelerate(n);
			System.out.println(v.getDetails());

			if (v.distanceTravelled >= 1000) {
				System.out.println("Winner! " + v.getDetails());
				raceFinished = true;
				break;
			}
			}
		}
	}
}
