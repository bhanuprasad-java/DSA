package AnonymousCalss;

public class LamdaExpretion {

	public static void main(String[] args) {
		
		Engine1 petrolEngine = () -> {
			System.out.println("Petrol Engine Has Been Started...");
		};
		
		Engine1 desileEngine = () -> {
			System.out.println("Desile Engine Has Been Started...");
		};
		
//		If We Only Have One Line Then We CAn Also Write Like This.
		Engine1 clgEngine = () -> System.out.println("CLG Engine Has Been Started...");
		
		petrolEngine.start();
		desileEngine.start();
		clgEngine.start();
	}
}
