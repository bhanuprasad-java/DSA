package AnonymousCalss;

public class EngineDriver {

	public static void main(String[] args) {
		
		Engine petrolEngine = new Engine() {
		
		 @Override
		 public void start()
		 {
			 System.out.println(" petrol Engine Starts...");
		 }
		 
		 @Override
		 public void stop()
		 {
			 System.out.println(" Petrol Engine Stopped...");
		 }
		 
		};
		 
		Engine diselEngine = new Engine() {
			
			 @Override
			 public void start()
			 {
				 System.out.println(" Desile Engine Starts...");
			 }
			 
			 @Override
			 public void stop()
			 {
				 System.out.println(" Desile Engine Stopped...");
			 }
		};
		Engine clgEngine = new Engine() {
			
			 @Override
			 public void start()
			 {
				 System.out.println(" CLG Engine Starts...");
			 }
			 
			 @Override
			 public void stop()
			 {
				 System.out.println(" CLG Engine Stopped...");
			 }
		};
		
		petrolEngine.start();
		petrolEngine.stop();
		
		
		diselEngine.start();
		diselEngine.stop();
		
		clgEngine.start();
		clgEngine.stop();
		
	}
}
