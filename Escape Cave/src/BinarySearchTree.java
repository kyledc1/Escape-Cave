// Program: BinarySearchTree
// Written by: Kyle De Castro
// Program Description: This program can create a binary search tree and can output the nodes and if key is found 
// File name: BinarySearchTree.java
// File description: This file is the main class as it can instantiate a BTS object
// Other files in this project:
// Challenges: How to make search ADT as well as inserting nodes as it is different compared to a binary tree
// Time Spent: 2+ hours
//
//               Revision History
// Date:                   By:                  Action:
// ---------------------------------------------------
// 03/29/2024              KDC                  created
// 04/17/2024              KDC                  reused and modified for assignment 4
public class BinarySearchTree {

    Node root;
    //created the node class here and changed int datas to String
    private static class Node {
        String value;
        Node left;
        Node right;

        Node(String value) {
            this.value = value;
        }
    }

    private Node nodeSort(Node position, String value) {
        if (position == null) {
            return new Node(value);
        }

        if (value.compareTo(position.value) < 0) {
            position.left = nodeSort(position.left, value);
        } else if (value.compareTo(position.value) > 0) {
            position.right = nodeSort(position.right, value);
        }

        return position;
    }

    public void insert(String value) {
        root = nodeSort(root, value);
    }

    private boolean searchRecursive(Node node, String key) {
        if (node == null) {
            return false;
        }

        if (key.equals(node.value)) {
            return true;
        } else if (key.compareTo(node.value) < 0) {
            return searchRecursive(node.left, key);
        } else {
            return searchRecursive(node.right, key);
        }
    }

    public boolean search(String key) {
        return searchRecursive(root, key);
    }

    private void inorderTraversal(Node node) {
        if (node != null) {
            inorderTraversal(node.left);
            System.out.print(node.value + " ");
            inorderTraversal(node.right);
        }
    }

    public void printInorder() {
        inorderTraversal(root);
        System.out.println();
    }
//keeping old main class in case I need for future
/*
public static void main(String[] args) {
   BinarySearchTree tree = new BinarySearchTree();
   tree.insert(5);
   tree.insert(2);
   tree.insert(4);
   tree.insert(9);
   tree.insert(6);

    tree.printInorder();
     
    int keyToSearch = 6;
     if (tree.search(keyToSearch)) {
         System.out.println(keyToSearch + " is in binary tree");
     } else {
         System.out.println(keyToSearch + " is in binary tree");
     }
}

}*/

}

