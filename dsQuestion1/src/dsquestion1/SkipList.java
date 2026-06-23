/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dsquestion1;

import java.util.Random;

/**
 *
 * @author aesar
 */
public class SkipList {
    ListNode head;
    ListNode tail;
    public final int NEG_INFINITY=Integer.MIN_VALUE;
    public final int POS_INFINITY=Integer.MAX_VALUE;
    public int heightList=0;
    Random random=new Random() ;
    
    public SkipList(){
        head=new ListNode (NEG_INFINITY);
        tail=new ListNode(POS_INFINITY);
        head.next=tail;
        tail.prev=head;
        
    }
    public ListNode search(int key){
        ListNode current = head;
        
        while(current.below!=null){
            current=current.below;
            while(key>= current.next.data){
                current=current.next;
            }
            
        }
           return current; 
    }
    
    public ListNode add(int key ){
        ListNode location = search(key);
        ListNode newNode;
        int level =-1;
        int headNumber=-1;  //başlangıç node un indexi
        
        if(location.data==key){
            return location;
        }do{
            headNumber++;
            level++;
            increaseHeight(level);
            newNode=location;
            
            while(location.above==null){
                location=location.prev;
            }
            location=location.above;
            newNode=addAfterAbove(location,newNode,key);
   
        }while(random.nextBoolean()==true);
                return newNode;
        }   
    
    
    public void increaseHeight(int level){
        if(level>=heightList){
            heightList++;
            addEmptyLevel();
        }
    }
    public void addEmptyLevel(){
        ListNode newHead=new ListNode(NEG_INFINITY);
        ListNode newTail=new ListNode(POS_INFINITY);
        
        newHead.next= newTail;
        newHead.below=head;
        newTail.prev=newHead;
        newTail.below=tail;
        head.above=newHead;
        tail.above=newTail;
        
        head=newHead;
        tail=newTail;
    }
    
    public ListNode addAfterAbove(ListNode location , ListNode newNode, int key){
        ListNode newNode2=new ListNode(key);
        ListNode beforeNewNode2=location.below.below;
        
        setBeforeAndAfterReferences(newNode,newNode2);
        setBelowAndAboveReferences(location,key,newNode2,beforeNewNode2);
        
        return newNode2;
    
    }
    
    public void setBeforeAndAfterReferences(ListNode newNode,ListNode newNode2){
        newNode2.next=newNode.next;
        newNode2.prev=newNode;
        newNode.next.prev=newNode2;
        newNode.next=newNode2;
    }
    public void  setBelowAndAboveReferences(ListNode location,int key,ListNode newNode2,ListNode beforeNewNode2){
        if(beforeNewNode2!=null){
            while(true){
                if(beforeNewNode2.next.data!=key){
                    beforeNewNode2 = beforeNewNode2.next;
                }else {
                    break;
                }
            }
            newNode2.below=beforeNewNode2.next;
            beforeNewNode2.next.above=newNode2;
            
        }
        if(location!=null){
            if(location.next.data==key){
                newNode2.above=location.next;
            }
        }
    }
    
    public void printList(){
        StringBuilder s1=new StringBuilder();
       // s1.append("\nSkipList starting with top-left most node.\n");
        ListNode start= head;
        ListNode theHighest=start;
        int level =heightList;
        while(theHighest!=null){
           s1.append("\nLevel : " + level + "\n");
            while(start!= null){
                s1.append(start.data);
                if(start.next!=null){
                  s1.append(" : ");
                }
                start=start.next;
            }
            theHighest=theHighest.below;
            start =theHighest;
            level--;
        }
      System.out.println(s1.toString()); 
       
    }
        
    }

