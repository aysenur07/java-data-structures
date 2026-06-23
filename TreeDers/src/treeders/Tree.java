/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package treeders;

/**
 *
 * @author aesar
 */
public class Tree {
    public Node root;
    
    public Tree(){
        this.root=null;
    }
    public void addNodeIterative(int data){ //döngü iterative ya da recorsive yaklaşımla
        if(this.root==null){
            this.root= new Node (data);
        }else{
            Node current=this.root;
            Node parent=null;
            while(current!=null){
                parent=current;
                if(current.key>data){
                    current=current.left;
                }else{
                    current=current.right;
                }
            }if(parent.key>data){
                parent.left=new Node(data);
            }else{
                parent.right= new Node(data);
            }
        }
                
    }
    public Node addNodeRecorsive(int data ,Node root){
        if(root==null){
            root= new Node(data);
            return root;
        }else{
            if(root.key>data){
                root.left=addNodeRecorsive(data,root.left);
            } else{
                root.right=addNodeRecorsive(data,root.right);
            }return root;
        }
        
    }
     public Node getRoot(){
            return this.root;}
     
    public void printPreOrder(Node root){
        if(root!=null){
            System.out.print(root.key + " ");
            printPreOrder(root.left);
            printPreOrder(root.right);
        }}
       
        
        public void printInOrder(Node root){
            if(root!=null){
                printPreOrder(root.left);
                System.out.print(root.key + " ");
                printPreOrder(root.right);
            }
        }
        public void printPostOrder(Node root){
            if(root!=null){
                 printPreOrder(root.left);
                 printPreOrder(root.right);
                 System.out.println(root.key + " ");
            }
        }
    }

