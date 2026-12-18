package BinarySearchTree;

public class TreeRecurrstion {
	
	Node root;

	public Node add(Node root, int data) {
		
		
		if(root == null)
		{
			return new Node(data);
		}
		
		if(root.data > data)
		{
			root.left = add(root.left , data);
		
		}else if(root.data < data)
		{
			root.right = add(root.right , data);               
		}
		
		return root;
	}

	public void inOrder(Node root) {
		
		if(root == null)
		{
			return;
		}
		
		inOrder(root.left);
		System.out.println(root.data);
		inOrder(root.right);
		
	}

	public void preOrder(Node root)
	{
		if(root == null)
		{
			return;
		}
		
		System.out.println(root.data);
		preOrder(root.left);
		preOrder(root.right);
	}
	
	public void postOrder(Node root) {
		
		if(root == null)
		{
			return ;
		}
		
		postOrder(root.left);
		postOrder(root.right);
		System.out.println(root.data);
		
	}
	
	
	
	

	

}
