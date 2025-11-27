package com.mycompany.csc229_bst_example;
/**
 *
 * @author MoaathAlrajab
 */
import java.util.LinkedList;
import java.util.Queue;

public class BinarySearchTree {
    private BstNode root;

    public boolean isEmpty() {
        return (this.root == null);
    }

    public void insert(Integer data) {

        System.out.print("[input: " + data + "]");
        if (root == null) {
            this.root = new BstNode(data);
            System.out.println(" -> inserted: " + data);
            return;
        }
        insertNode(this.root, data);
        System.out.print(" -> inserted: " + data);
        System.out.println();
    }

    private BstNode insertNode(BstNode root, Integer data) {

        BstNode tmpNode = null;
        System.out.print(" ->" + root.getData());
        if (root.getData() >= data) {
            System.out.print(" [L]");
            if (root.getLeft() == null) {
                root.setLeft(new BstNode(data));
                return root.getLeft();
            } else {
                tmpNode = root.getLeft();
            }
        } else {
            System.out.print(" [R]");
            if (root.getRight() == null) {
                root.setRight(new BstNode(data));
                return root.getRight();
            } else {
                tmpNode = root.getRight();
            }
        }
        return insertNode(tmpNode, data);
    }
    //Traversal → Left → Node → Right
    public void inOrderTraversal() {
        doInOrder(this.root);
    }

    private void doInOrder(BstNode root)
    {
        if (root== null) // base case
            return;
        doInOrder(root.getLeft());
        System.out.print(root.getData() + " ");
        doInOrder(root.getRight());
    }
    //Pre-Order Traversal → Node → Left → Right
        public void preOrderTraversal() {
        doPreOrder(this.root);
    }
    private void doPreOrder(BstNode root) {
        if (root ==null) return;
        System.out.print(root.getData() + " ");
        doPreOrder(root.getLeft());
        doPreOrder(root.getRight());
    }
    //Returns height of tree
    public Integer findHeight() {
        return height(root);
    }
    private int height(BstNode node){
        if (node== null)
            return-1;
        // Height = 1 + max
        return 1 + Math.max(height(node.getLeft()), height(node.getRight()));
    }
   // Returns depth
    public int getDepth(BstNode node) {
        return depth(root, node, 0);
    }
    private int depth(BstNode current, BstNode target, int level) {
        if (current == null) return -1; // not found
        if (current == target) return level; // found → return level
        // Search left subtree
        int left = depth(current.getLeft(), target, level + 1);
        if (left != -1) return left;
        // Otherwise search right subtree
        return depth(current.getRight(), target, level + 1);
    }
    // Prints the structure of the BST
   public void print() {
       System.out.println("\n==== BST Print ===== \n");
       print("", root, false);
   }
    private void print(String prefix, BstNode node, boolean isLeft) {
        if (node== null) return;
        // Prints tree like a structure
        System.out.println(prefix + (isLeft ? "├── " : "└── ") + node.getData());
        // Recursively print left and right
        print(prefix + (isLeft ? "│   " : "    "), node.getLeft(), true);
        print(prefix + (isLeft ? "│   " : "    "), node.getRight(), false);
    }
}
