/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package treeelemansilme;

/**
 *
 * @author aesar
 */
public class TreeElemanSilme {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Tree bst = new Tree();
        bst.root=bst.insert(bst.root,10);
        bst.root=bst.insert(bst.root,5);
        bst.root=bst.insert(bst.root,15);
        bst.root=bst.insert(bst.root,20);
        bst.root=bst.insert(bst.root,4);
        bst.root=bst.insert(bst.root,8);
        bst.root=bst.insert(bst.root,12);
        bst.inOrder(bst.root);
        bst.root=bst.delete(bst.root, 10);
               System.out.println(" ");
        System.out.println("kök düğümdeki değer: " + bst.root.data);
        
        
        
        
    }
    
}
