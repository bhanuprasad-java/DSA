package HashMap;

public class Hashmap {

	Node[] bukets;

	public Hashmap(int size)
	{
		this.bukets = new Node[size];
	}

	public void put(int key , String value)
	{
		Node nn = new Node(key,value);
		int index = getindex(key);

		if(bukets[index] == null)
		{
			bukets[index] = nn;
			return;
		}

		Node temp = bukets[index];

		if(temp.key == key)
		{
			temp.value = value;
			return;
		}

		while(temp.next != null)
		{
			if(temp.key == key)
			{
				temp.value = value;
				return;
			}
			temp = temp.next;
		}
		temp.next = nn;
	}

	private int getindex(int key) {
		return key % bukets.length;
	}

	public String get(int key) {

		int index = getindex(key);
		Node temp = bukets[index];

		if(temp == null)
		{
//			System.out.println("No Such Element Exists...");
			return "no Such Elemets Exists...";
		}

		if(temp.key == key)
		{
			return temp.value;
		}

		while(temp.next != null)
		{
			if(temp.key == key)
			{
				return temp.value;
			}
			temp = temp.next;
		}

		return "No Such Elemets Exists...";
	}

	public boolean remove(int key) {
		
		int index = getindex(key);
		Node temp = bukets[index];
		Node prev = null;
		
		if(temp == null)
		{
			return false;
		}
		if(temp.key == key)
		{
			bukets[index] = temp.next;
			return true;
		}
		
		while(temp.key != key)
		{
			if(temp.key == key)
			{
				prev.key = temp.key;
				return true;
			}
			prev = temp;
			temp = temp.next;
		}
		return false;
	}
	

	public void dispaly() {
		
		boolean isEmpty = true;
		
		for(int i = 0 ; i < bukets.length ; i++)
		{
			Node temp = bukets[i];
			
			while(temp != null)
			{
				System.out.println("key = "+temp.key+"  value = "+temp.value);
				isEmpty = false;
				temp = temp.next;
			}
		}
		
		if(isEmpty)
		{
			System.out.println("HashMap is Empty...");
		}
	}
	


	public String contains(int key) {
		
		int index = getindex(key);
		Node temp = bukets[index];
		
		while(temp != null)
		{
			if(temp.key == key)
			{
				return "Contains the key...";
			}
			temp = temp.next;
		}
		
		return "Key Not Found....";
	}


	
}

