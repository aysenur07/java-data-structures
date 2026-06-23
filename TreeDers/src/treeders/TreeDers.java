/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package treeders;

/**
 *
 * @author aesar
 */
public class TreeDers {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Tree bst = new Tree();
        bst.root=bst.addNodeRecorsive (5,bst.getRoot());
         bst.root=bst.addNodeRecorsive (10,bst.getRoot());
         bst.root=bst.addNodeRecorsive (3,bst.getRoot());
         System.out.println(" ");
        bst.printPreOrder(bst.getRoot());
        System.out.println(" ");
        bst.printInOrder(bst.getRoot());
        System.out.println(" ");
        bst.printPostOrder(bst.getRoot());
        System.out.println(" ");
        
    }
    
}
