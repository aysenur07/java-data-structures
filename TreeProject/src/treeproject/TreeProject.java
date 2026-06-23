/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package treeproject;

/**
 *
 * @author aesar
 */
public class TreeProject {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        BTree bt= new BTree();
        bt.root=bt.insert(bt.root,10);
        bt.root=bt.insert(bt.root,15);
        bt.root=bt.insert(bt.root,8);
        bt.root=bt.insert(bt.root,20);
        bt.root=bt.insert(bt.root,4);
        bt.root=bt.insert(bt.root,12);
        System.out.println("kökün datası   " + bt.root.data);
        System.out.println("kökün sağındakinin datası   " + bt.root.right.data);
        System.out.println("kökün solundakinin datası   " + bt.root.left.data);
        System.out.println("kökün solundakinin solundaki datası   " + bt.root.left.left.data);
        System.out.println("kökün sağındakinin sağındaki datası   " + bt.root.right.right.data);
        System.out.println("kökün sağındakinin solundaki datası   " + bt.root.right.left.data);
        
        
    }
    
}
