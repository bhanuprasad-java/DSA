package HashMap;

public class ProgramDriver {

	public static void main(String[] args) {
		
		Hashmap hm = new Hashmap(5);
		
		hm.put(101, "Allen");
		hm.put(102, "Koushik");
		hm.put(103, "Amith");
		hm.put(107, "Mukesh");
		hm.put(112, "Ram");
		hm.put(113, "Sham");
		hm.put(114, "Abhi");
		hm.put(117, "Abhi1");
		
		System.out.println(hm.bukets[2].next.next.next.value);

		System.out.println(hm.get(100));
		
		hm.remove(100);	
		hm.dispaly();
		
		System.out.println();
		System.out.println(hm.contains(102));
	}
}
