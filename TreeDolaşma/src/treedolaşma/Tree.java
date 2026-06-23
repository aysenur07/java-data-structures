/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package treedolaşma;

/**
 *
 * @author aesar
 */
public class Tree {
    Node root ;
     public Tree(){
         root=null;
     }
     public Node newNode(int data){
         root=new Node(data);
     return root;}
     public Node insert(Node root, int data){
         if(root!=null){
         if(data<root.data){
             root.left= insert(root.left,data);}
         else{
             root.right=insert(root.right,data);}}
         else{
                 root= newNode(data);
             
         }return root;
     }
     public void preOrder(Node root){ 
         if(root!=null){
             System.out.print(root.data + " ");
             preOrder(root.left);
             preOrder(root.right);
         } }
    public void inOrder(Node root){
        if(root!=null){
        inOrder(root.left);
        System.out.print(root.data + " ");
        inOrder(root.right);
        
    }   }
    public void postOrder(Node root){
         if(root!=null){
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.data + "  ");
         }
                
    }
    public int height (Node root){
        if(root==null){
            return 0;
        }
        else{
            int sol =0,sag=0;
            sol=height(root.left);
            sag= height(root.right);
        if(sol> sag){
            return sol+1;}
            else{
            return sag+1;
                    
                    }
        }
        
    }
    public int size (Node root){
        if(root==null){
            return 0;
        }
        else{
            return size(root.left)+1 +size(root.right);
        }
    }
      public Node delete (Node root , int x ){
        Node t1,t2;
        if(root==null){
            return null;}
            if(root.data==x){
                if(root.left==root.right){ //silincek düğümün altında dal (düğüm) yok demek
                    root =null;
                    return null;}
                else if(root.left == null){
                    t1.root.right
                
                }                    
                }
            }
     
     }
     
         

