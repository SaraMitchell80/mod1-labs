package lab003;

public class Vehicle {
	public int speed;
	public int lane;
	public int distanceTravelled;
	public RegistrationPlate registrationPlate;
	private static int count = 0;
	
	public Vehicle(int speed, int lane) {
		this.speed = speed;
		this.lane = lane;
		this.registrationPlate = RegistrationPlateFactory.getNextRegistrationPlate();
		count++;
	}
		public static int getCount() {
		    return count;
		}
	
	void accelerate(int amount) {
		speed += amount;
		if (speed > 200) {
				speed = 200;
				}
				distanceTravelled += amount;
	}
	
	void brake(int amount) {
		speed -= amount;
		if (speed < 0) {
				speed = 0;
			}
	}
	
	public String getDetails() {
		return "Speed: " + speed + ", Lane: " + lane + ", Distance: " + distanceTravelled + ", Plate: " + registrationPlate.getNumber();
	}

}
