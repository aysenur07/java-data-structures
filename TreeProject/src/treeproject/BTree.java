/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package treeproject;

/**
 *
 * @author aesar
 */
public class BTree {
    Node root;
    public BTree(){
        root=null;
    }
    public Node newNode(int data){
     root= new Node(data);
        System.out.println(data +"   data ağaca eklendi");
    return root;
    }
   public Node insert(Node root , int data){
       if(root!= null){
           if(data < root.data){
               root.left= insert(root.left ,data);
           }else{
               root.right= insert(root.right,data);
           }
       }else{
           root=newNode(data);
          
       }
        return root;
   }}