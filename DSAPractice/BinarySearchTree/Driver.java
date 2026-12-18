package BinarySearchTree;

public class Driver {


public static void main(String[] args) {
			
		BinarySearch b = new BinarySearch();
			
		b.add(20);
		b.add(10);
		b.add(30);
		b.add(5);
		b.add(50);
		b.add(25);
		
		
		System.out.println("Binary Search Tree :");
		System.out.println(b.root.data);
		System.out.println(b.root.left.data);
		System.out.println(b.root.left.left.data);
		System.out.println(b.root.right.data);
		System.out.println(b.root.right.right.data);
		System.out.println(b.root.right.left.data);
		System.out.println(b.root.right.right.data);
			
		System.out.println("\n Contains : ");
		b.contains(50);
		
		System.out.println("\n");
		b.add(30);
	
	TreeRecurrstion t = new TreeRecurrstion();
	
	t.root = t.add(t.root,20);
	t.root = t.add(t.root,10);
	t.root = t.add(t.root, 30);
	t.root = t.add(t.root, 5);
	t.root = t.add(t.root, 50);
	t.root = t.add(t.root, 25);
	
	
	System.out.println("\n\nTree Recurssion : ");
	System.out.println(t.root.data);
	System.out.println(t.root.left.data);
	System.out.println(t.root.left.left.data);
	System.out.println(t.root.right.data);
	System.out.println(t.root.right.right.data);
	System.out.println(t.root.right.left.data);
	System.out.println(t.root.right.right.data);
	
	System.out.println("\ninOredr : ");
	
	t.inOrder(t.root);
	
	System.out.println("\npreOrder : ");
	
	t.preOrder(t.root);
	
	System.out.println("\npostOredr : ");
	
	t.postOrder(t.root);
		
	}
}
