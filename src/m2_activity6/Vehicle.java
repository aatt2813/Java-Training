package m2_activity6;

public abstract class Vehicle {
	
		protected int numberOfWheels;
		protected String brand;

		public Vehicle(int numberOfWheels, String brand) {
			
				this.numberOfWheels = numberOfWheels;
				this.brand = brand;
				
		}

		public abstract void startEngine();

		public void destroy() {
			
				System.out.println(brand + " vehicle is destroyed.");
				
		}
		
}
