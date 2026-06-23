/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package treedolaşma;

/**
 *
 * @author aesar
 */
public class TreeDolaşma {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Tree bst = new Tree();
        bst.root=bst.insert(bst.root , 10);
        bst.root=bst.insert(bst.root , 8);
        bst.root=bst.insert(bst.root , 15);
        bst.root=bst.insert(bst.root , 5);
        bst.root=bst.insert(bst.root , 12);
        bst.root=bst.insert(bst.root , 20);
        bst.root=bst.insert(bst.root , 9);  
        
        System.out.println("preOrder: ");
        bst.preOrder(bst.root);
        
        System.out.println();
        
        System.out.println("inOrder: ");
        bst.inOrder(bst.root);
        
        System.out.println();
        
        System.out.println("postOrder: ");
        bst.postOrder(bst.root);
        System.out.println(" \n ağacın yüksekliği :" + bst.height(bst.root));  // 0 'dan sayıyor bu kod
        System.out.println( "\n ağaç üzerindeki eleman sayısı : "+ bst.size(bst.root));
        
    
  
            
        }
    
    
}