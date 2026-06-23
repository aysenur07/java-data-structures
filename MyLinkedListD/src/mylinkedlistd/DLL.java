/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mylinkedlistd;

/**
 *
 * @author aesar
 */
public class DLL {
   public Node tail;
   public Node head;
   public int size;
   public DLL(){
       this.tail=null;
       this.head=null;
       this.size=0;
   }
        public boolean isEmpty(){
        
        return (this.head == null);
    }
        public void addNode(int data,String name){
            Node element =new Node(data,name);
            if(this.tail==null){
                this.head=element;
                this.tail=element;
                this.size++;
            }
            
            else{
                this.tail.next=element;
                element.prev=this.tail;
                this.tail=element;
                this.size++;
            }
            
            
        }
        public void deleteNode(int key){
             Node currNode   = this.head;
            if( currNode.size ==1 && key==currNode.id ){
                this.size--;
                 System.out.println("Element has id "+ currNode.id + " founded and deleted");
                 this.head=currNode.next;
                 this.head.prev=null;
            }
            else{
                if(this.tail.id==key){
                      this.size--;
           System.out.println("Element has id "+ this.tail.id + " founded and deleted");
                this.tail.prev=this.tail;
                 this.tail.next=null;     
                }
                else{
                    while(currNode!= null){
                        if(currNode.id==key){
                            currNode.prev.next=currNode.next;
                            currNode.next.prev=currNode.prev;
                            this.size--;
                              System.out.println("Element has id "+ currNode.id + " founded and deleted");     
                       break; 
                        }
                        currNode=currNode.next;
                        
                    }
                     if ( currNode == null){
                System.out.println(key + " not found in the list");
                }}}}
        public void addOrder(int data,String name){
            Node newOrder=new Node(data,name);
                    
               if(this.head==null){
                this.head=newOrder;
                this.tail=newOrder;
            }
            else{
                if(this.head.id>=newOrder.id){
                    this.head.prev=newOrder;
                    newOrder.next=this.head;
                    this.head=newOrder;
                    
                } else if(newOrder.id>this.head.id&&newOrder.id<this.tail.id){
                    Node temp=this.head.next;
                    while(temp.id>newOrder.id){
                        temp=temp.next;
                        temp.prev.next=newOrder;
                        newOrder.prev=temp.prev;
                        temp.prev=newOrder;
                        newOrder.next=temp;
                    }}
                    else{
                    this.tail.next=newOrder;
                    this.tail=newOrder;
                            
                            }
                }
                
            }
        public void printNode(){
            Node currNode= this.head;
            System.out.println("\nDOUBLY LINKED LIST");
             System.out.print("null <--->");
             while (currNode != null) {
            
            System.out.print(" {id:" + currNode.id + "   " + currNode.name + "}  <--->");
            
            currNode = currNode.next;
        }
        System.out.println("  null");
          
    }
    
            
        }
            
  
            
            
            
        
        

