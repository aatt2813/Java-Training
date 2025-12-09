package m2_activity6;

public class Seatwork_6 {

		public static void main(String[] args) {		
			
				Car car = new Car(4, "Toyota");
				Truck truck = new Truck(6, "Volvo");

				// Call inherited/implemented methods
				car.startEngine();
				truck.startEngine();
				car.refuel();
				truck.refuel();

				// Destroy vehicles
				destroyVehicle(car);
				destroyVehicle(truck);
				
		}

		public static void destroyVehicle(Vehicle vehicle) {
			
				vehicle.destroy();
				
		}
		
}
