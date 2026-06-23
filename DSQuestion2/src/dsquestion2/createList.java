/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dsquestion2;

/**
 *
 * @author aesar
 */
public class createList {
         // 210315082 Ayşenur Sarıot - 210315079 Şevval Ok
     public ListNode head;
     public ListNode tail;
     public int size;
     
   
    public createList(){
    this.head=head;
    this.size=0;
   }
    
     public void addNode(int number){
             
         ListNode newNode= new ListNode(number);
         
           if (head == null ){
            head = newNode;
            tail=newNode;
         } else{
               tail.next = newNode;
               tail = newNode;
           }
         }
     public void sortList(){
         ListNode current=head,index=null;
         int temp;
         
         if (head == null) {
            return;
        }
        else {
            while (current != null) {
               
                index = current.next;
                
 
                while (index != null) {
                   
                    if (current.value > index.value) {
                        temp = current.value;
                        current.value = index.value;
                        index.value = temp;
                    }
 
                    index = index.next;
                }
                current = current.next;
            }
         
     }
                      
       
     }
      public void display()
    {
       
        ListNode current = head;
 
        if (head == null) {
            System.out.println("List is empty");

        }
        while (current != null) {
           
           
               System.out.print(current.value+ " ");
            current = current.next;
        
        }
        System.out.println();
    }
    

    public static ListNode mergeSortedLists(ListNode l1 , ListNode l2){
        ListNode temp = new ListNode(0);
        ListNode tail = temp;
        while (l1 !=null && l2!=null){
            if(l1.value< l2.value){
                tail.next =l1;
                l1=l1.next;
            }
            else if(l1.value>l2.value){
                tail.next= l2;
                l2=l2.next;
            }else if(l1.value == l2.value  ){
                tail.next=l1;
                l1=l1.next;
                l2=l2.next;
            
            }
            tail=tail.next;
        }
         if(l1==null){
             tail.next=l2;
         }else{
             tail.next=l1;
         }
         return temp.next;
    }
  
    
    
 
    
}