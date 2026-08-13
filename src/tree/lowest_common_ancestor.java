package tree;

import tree.binary_search_insert.Node;

public class lowest_common_ancestor {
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
	
	public static int lowest_common_ancestor(Node root,int n1,int n2) {
		
		if(root==null){
			return 0;
		}
		
		if(n1<root.data && n2<root.data) {
			return lowest_common_ancestor(root.left, n1, n2);
		}
		if(n1>root.data && n2>root.data) {
			return lowest_common_ancestor(root.right, n1, n2);
		}
		return root.data;
	}
	public static void main(String[] main) {
		Node root=new Node(25);
		root.left=new Node(10);
		root.right=new Node(40);
		root.left.left=new Node(5);
		root.left.right=new Node(20);
		root.right.left=new Node(30);
		root.right.right=new Node(50);
		int n1=5;
		int n2=20;
		System.out.println(root.data);
		int lca=lowest_common_ancestor(root,n1,n2);
		System.out.println(lca);
		
	}
}
