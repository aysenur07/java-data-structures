/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dtquestion2;

/**
 *
 * @author aesar
 */
public class createList {
      public ListNode head;
     public int size;
     
   
    public createList(){
    this.head=head;
    this.size=0;
   }
    
     public ListNode addSortedNode(int number){
         ListNode newNode= new ListNode(number);
         
           if (head == null ){
            head = newNode;
         } 
           ListNode current = head;
           ListNode temp=null;
           while (current!=null&& current.value<newNode.value){
               temp=current;
               current=current.next;
           }
           newNode.next=current;
           temp.next=newNode;
           return head;
        
}
                      
       

    

    public ListNode mergeSortedLists(ListNode l1 , ListNode l2){
        ListNode temp = new ListNode(0);
        ListNode current = temp;
        while (l1 !=null && l2!=null){
            if(l1.value< l2.value){
                current =l1;
                l1=l1.next;
            }
            else if(l1.value>l2.value ){
                current = l2;
                l2=l2.next;
            }
            else {
                current = l1;
                l1=l1.next;
            }
            current=current.next;
        }
return temp.next;
    }
    
    

}
