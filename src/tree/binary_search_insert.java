package tree;

public class binary_search_insert {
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
			public static Node insert(Node root,int key) {
				
				if(root==null) 
					return new Node(key);
				
				 if(key>root.data) {
					root.right=insert(root.right,key);
					
				}
				
				else if(root.data>key) {
					root.left=insert(root.left,key);
				}
				return root;
				}
			
			public static void inorder(Node root) {
			    if (root == null)
			        return;

			    inorder(root.left);
			    System.out.print(root.data + " ");
			    inorder(root.right);
			}
		
		public static void main(String[] main) {
				Node root=new Node(25);
				root.left=new Node(10);
				root.right=new Node(40);
				root.left.left=new Node(5);
				root.left.right=new Node(20);
				root.right.left=new Node(30);
				root.right.right=new Node(50);
				int key=60;
				
				root = insert(root, 60);
				System.out.println(root.data);
				inorder(root);
				
				insert(root,key);
				
			}


	}

