package com.git.GitHub;

import java.util.*;

class Tree {
    Tree leftNode;
    int value;
    Tree rightNode;
    public Tree() {
        this.leftNode = null;
        value = 0;
        this.rightNode = null;
    }
    public Tree(int value) {
        this.leftNode = null;
        this.value = value;
        this.rightNode = null;
    }

    static Tree sortBst(ArrayList<Integer> arr, int start, int end){
        if(start > end) return null;

        int mid = start + (end - start)/2;
        Tree root = new Tree (arr.get(mid));

        root.leftNode = sortBst(arr, start, mid-1);
        root.rightNode = sortBst(arr, mid+1, end);

        return root;
    }
    void insert(int toinsert) {
        Tree temp = this;
        while(true) {
            if(toinsert > temp.value) {
                if(temp.rightNode == null) {
                    temp.rightNode = new Tree(toinsert);
                    break;
                }
                temp = temp.rightNode;
            }
            else {
                if(temp.leftNode == null) {
                    temp.leftNode = new Tree(toinsert);
                    break;
                }
                temp = temp.leftNode;
            }
        }
    }
    Tree search(int k) {
        Tree temp = this;
        while(temp != null) {
            if(k == temp.value) return temp;
            if(k > temp.value) temp = temp.rightNode;
            else temp = temp.leftNode;
        }
        return null;
    }
    void preOrder(Tree t) {
        if(t == null) return;
        System.out.print(t.value + " "); // get value
        preOrder(t.leftNode); // go left
        preOrder(t.rightNode); // go right
    }

    // Inorder gives sorted order
    void inOrder(Tree t) {
        if(t != null) {
            inOrder(t.leftNode); // go left
            System.out.println(t.value); // get value
            inOrder(t.rightNode); // go right
        }
    }

    void postOrder(Tree t) {
        if(t == null) return;
        preOrder(t.leftNode); // go left
        preOrder(t.rightNode); // go right
        System.out.print(t.value + " "); // get value
    }
    static void levelOrder(Queue<Tree> q, Tree root) {
        q.add(root);
        while(!q.isEmpty()) {
            int size = q.size();
            for(int i = 0; i < size; i++) {
                Tree node = q.poll();
                System.out.print(node.value + " ");
                if(node.leftNode != null) q.add(node.leftNode);
                if(node.rightNode != null) q.add(node.rightNode);
            }
            System.out.println("");
        }
    }
    boolean same(Tree p, Tree q) {
        if(p == null && q == null) return true;
        if((p != null && q == null) || (p == null && q != null)) return false;
        if(p.value != q.value) return false;
        boolean left = same(p.leftNode, q.leftNode);
        boolean right = same(p.rightNode, q.rightNode);
        return left && right;
    }
};
public class TreeDS {
    public static void main(String[] args) {
//        Tree t = new Tree(12);
//        t.insert(14);
//        t.insert(15);
//        t.insert(13);
//        t.insert(10);
//        t.insert(11);
//        t.insert(9);
//        t.postOrder(t);
//        boolean searchNode = t.search(15);
//        System.out.println(searchNode);
        Queue<Tree> q = new ArrayDeque<>();
        ArrayList<Integer> arr = new ArrayList<>(List.of(-10,-3,0,5,9));
        Tree newTree = Tree.sortBst(arr, 0, arr.size() - 1);
        Tree.levelOrder(q, newTree);
    }
}