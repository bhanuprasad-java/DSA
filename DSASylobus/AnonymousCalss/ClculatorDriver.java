package AnonymousCalss;

public interface ClculatorDriver {

	public static void main(String[] args) {
		
		Calculator addition = (int a , int b) -> {
			return a+b;
		};
		
		Calculator substraction = (int a , int b) -> {
			return a-b;
		};
		
		Calculator multiplication = (int a , int b) -> {
			return a*b;
		};
		
		Calculator division = (int a , int b) -> {
			return a*b;
		};
		
		
		System.out.println("Addition  -> "+addition.calculate(10, 20));
		System.out.println("Substarction -> "+substraction.calculate(60, 20));
		System.out.println("Multiplication -> "+multiplication.calculate(10, 20));
		System.out.println("Division -> "+division.calculate(500, 20));

	}
}
