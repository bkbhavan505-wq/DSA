package tree;

import tree.inorder_traversal.Node;

public class binary_search_tree {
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
		public static boolean binary_search_tree(Node root,int key) {
			
			if(root==null) 
				return false;
			
			else if(key>root.data) {
				return binary_search_tree(root.right,key);
			}
			
			else if(root.data==key) {
				return true;
			}
			else {
					return binary_search_tree(root.left,key);
				}
			}
	
	public static void main(String[] main) {
			Node root=new Node(25);
			root.left=new Node(10);
			root.right=new Node(40);
			root.left.left=new Node(5);
			root.left.right=new Node(20);
			root.right.left=new Node(30);
			root.right.right=new Node(50);
			int key=20;
			
			System.out.println(binary_search_tree(root,key));
		}


}
