package BinarySearchTree;

public class BinarySearch {

	Node root;
	
	public void add(int data) {
		
		Node nn = new Node(data);
		
		if(root == null)
		{
			root = nn;
			return;
		}
		
		Node temp = root;
		
		while(temp.data != data)
		{
			if(temp.data > data)
			{
				
				if(temp.left == null)
				{
					temp.left = nn;
					return;
				}
				temp = temp.left;
				
			}else if(temp.data < data)
			{
				if(temp.right == null)
				{
					temp.right = nn;
					return;
				}
				temp = temp.right;
			}
		}
		
			System.out.println("The added value can't be Dublicate...");
	}
	
	
	public void contains(int data) {
		
		if(root == null)
		{
			System.out.println("The Binary Tree Is Empty...");
			return;
		}
		
		Node temp = root;
		
		while(temp != null)
		{
			if(temp.data == data)
			{
				System.out.println("The Binary Tree Contains "+data);
				return;
				
			}else if(temp.data < data) 
			{
				temp = temp.right;
			}else if(temp.data > data)
			{
				temp = temp.left;
			}
		}
		
		System.out.println("The Binary Tree Dosen't Contain "+data);
	}



	
}
