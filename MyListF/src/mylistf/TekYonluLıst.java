/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mylistf;

/**
 *
 * @author aesar
 */
public class TekYonluLýst {
    Node head=null;
    Node tail=null ;   

 public void basaEkle(int x ){
     Node eleman = new Node() ;
     eleman.data=x;
   if(head==null){
       eleman.next=null;
       head=eleman;
       tail=eleman;
       System.out.println("liste yapýsý oluþturuldu ilk eleman eklendi");
     
 }else{
       eleman.next=head;
       head=eleman;
       System.out.println("baþa eleman eklendl");
   }
}
 public void arayaekleme(int indis,int x){
     Node eleman = new Node();
     eleman.data=x;
     if(head==null&&indis==0){
         eleman.next=null;
         head=eleman;
         tail=eleman;
         System.out.println("liste yapýsý oluþturuldu , ilk eleman eklendi");
     }
     else if(head!=null && indis==0){
         eleman.next=head;
         head=eleman;
         System.out.println(indis + ".sýraya eleman eklendi");
     }
     else{
         int n =0;
         Node temp=head;
         Node temp2=head;
        while (temp.next!=null){
            n++;
            temp2=temp;
            temp=temp.next;}
         if(n==indis){
            temp2.next=eleman;
            eleman.next=temp;
             System.out.println("eleman eklendi");}

         
        else{
                temp=head;
                temp2=head;
                int i=0;
                while(i!=indis){
                temp2=temp;
                temp=temp.next;
                i++;}
                temp2.next=eleman;
                eleman.next=temp;
                System.out.println(indis +". sýraya yeni eleman eklendi");
                }
     }}
    
     

 public void sonaEkleme(int x){
     Node eleman=new Node();
     eleman.data=x;
     if(head==null){
         eleman.next=null;
         head=eleman;
         tail=eleman;
         System.out.println("liste yapýsý oluþuturuldu, ilk eleman eklendi");
     }else{
         eleman.next=null;
         tail.next=eleman;
         tail=eleman;
         System.out.println("sona eleman eklendi");
     }}
 public void bastanSil(){
     if(head==null){
         System.out.println("liste boþ,listenecek eleman yok");
     }
     else if(head.next==null){
         head=null;
         tail=null;
         System.out.println("listedeki tek eleman da silindi");
        }else{
         head=head.next;
         System.out.println("liste baþýndaki eleman silindi");
     }
 }
  public void sondanSil(){
      if(head==null){
          System.out.println("liste boþ , silinecek eleman yok");
      }else if(head.next==null){
          head=null;
          tail=null;
          System.out.println("kalan son eleman da silindi");
      }else{
          Node temp=head;
          Node temp2=head;
          while(temp.next!=null){
            temp2=temp;
            temp=temp.next;}
          temp2.next=null;
          tail=temp2;
              
      }
      }
  public void aradanSil(int indis){
      if(head==null){
          System.out.println("liste boþ , silinecek eleman bulunamadý");
      }
      else if(head.next==null&& indis==0){
          head=null;
          tail=null;
          System.out.println("son kaalan eleman da silindi");
      }else if(head.next!=null&&indis==0){
          head=head.next;
          System.out.println("baþtaki eleman silindi");
      }
      else{
          int i=0;
          Node temp=head;
          Node temp2 = head;
          while(temp!=null){
              i++;
              temp2=temp;
              temp=temp.next;
          }
           if(i==indis){
               temp2.next=null;
               tail=temp2;
               System.out.println("listedeki son eleman silindi");
           }else{
               temp=head;
               temp2=head;
               int j=0;
           while(j!=indis){
               temp2=temp;
               temp=temp.next;
               j++;
           }
           
           temp2.next=temp.next;
               System.out.println("aradaki eleman silindi");
           }
           }
  } 
      public  void printAll(){
        if(head==null){
            System.out.println("liste yapýsý boþ.");
        }else{
            Node temp=head;
            System.out.print("baþ-->");
            while (temp!=null){
                System.out.print(temp.data + "-->"  );
                temp=temp.next;}
            System.out.println("son");
            }
     }


    }

