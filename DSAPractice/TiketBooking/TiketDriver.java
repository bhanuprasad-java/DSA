package TiketBooking;

public class TiketDriver {

	public static void main(String[] args) {
		
//		TiketProcess ts = new TiketProcess();
//		
//		ts.book("Ramu");
//		ts.book("Somu");
//		ts.book("Mala");
//		ts.book("Sheela");
//		ts.book("Shakeela");
//		ts.book("Raghu");
//		
//		
//		System.out.println("---Performing Cancellation---");
//		
//		ts.cancel("Sheela");
		
		TiketBookingProcess tbp = new TiketBookingProcess();
		
		tbp.booktiket("Ramu");
		tbp.booktiket("Raghu");
		tbp.booktiket("Somu");
		tbp.booktiket("Mala");
		tbp.booktiket("Suma");
		
		tbp.booktiket("Seeta");
		tbp.booktiket("Gopal");
		
		
		tbp.cancelTiket("Somu");

	
	}
}
