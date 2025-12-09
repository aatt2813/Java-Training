package m2_activity6;

// Car.java
public class Car extends Vehicle implements Refuelable {

		public Car(int numberOfWheels, String brand) {
			
				super(numberOfWheels, brand);
				
		}

		@Override
		public void startEngine() {
			
				System.out.println(brand + " car engine started.");
				
		}

		@Override
		public void refuel() {
			
				System.out.println(brand + " car is refueling.");
				
		}
		
}
