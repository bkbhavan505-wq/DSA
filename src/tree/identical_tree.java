package tree;

import tree.lowest_common_ancestor.Node;

public class identical_tree {

	static class Node{
		int data;
		Node right;
		Node left;
		
		Node(int data){
			this.data=data;
			left=null;
			right=null;
		}
	}
	
	public static boolean isidentical_tree(Node root1,Node root2) {
		
		if(root1 ==null && root2 ==null)
			return true;
		
		if(root1 ==  null && root2 !=null)
			return false;
		
			
			if(root1.data != root2.data) 
				return false;
		
			return isidentical_tree(root1.left, root2.left) && isidentical_tree(root1.right, root2.right);
			
	}
	public static void main(String[] main) {
		
		Node root1=new Node(25);
		root1.left=new Node(10);
		root1.right=new Node(40);
		
		Node root2=new Node(25);
		root2.left=new Node(10);
		root2.right=new Node(40);
		System.out.println(root1.data);
		System.out.println(root2.data);
		
		boolean result=isidentical_tree(root1, root2);
		System.out.println(result);
	}
}
