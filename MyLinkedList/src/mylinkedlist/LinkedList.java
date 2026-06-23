/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mylinkedlist;

/**
 *
 * @author aesar
 */
public class LinkedList {
   public Node head;
   public int size;
   
   public LinkedList(){
       this.head=null;
       this.size=0;
   }
     public boolean isEmpty(){
         return (this.head==null);
     } 
     
     public void addNode(Node newNode){
         Node current= this.head;
         if(current==null){
             this.head=newNode;
             this.size++;
                     
         }
         else{
             while(current.next!= null){
                 current=current.next;
             }
            current.next= newNode;
            this.size++;
            
         }}
         public void deleteNode(Node temp){
              temp=this.head;
           
             if(this.head==null){
                 System.out.println("List is empty");
             }else if(this.head.next==null){
              this.head=null;
                 System.out.println("first eleman is deleted ");
             }
             else if(temp.next.next!=null){
		  
			temp=temp.next;
		
               
		
	    temp.next=null;
		System.out.println("Last eleman was deleted.");
             }
             
                     
                     
                   
             
             }

         public void printList(){
             Node currNode= this.head;
             System.out.println("LinkedList:");
             while(currNode!=null){
                 System.out.print("node name:" + currNode.name +"  node id:"+currNode.id + "--->");
             currNode=currNode.next;}
             System.out.println(" ");
                 
                 
                 
             }
             
             
             
             
         
              
   
         
     }

