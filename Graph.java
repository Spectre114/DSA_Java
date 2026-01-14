package com.git.GitHub;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;
import java.util.Scanner;

class GraphImpl {
    static Scanner sc = new Scanner(System.in);

    static void dfs(int start, int[] vis, ArrayList<Integer>[] graph) {
        // Stack, DFS, vis
        vis[start] = 1;
        System.out.print(start + " ");
        for(Integer adj:graph[start]) {
            if(vis[adj] != 1) {
                dfs(adj, vis, graph);
            }
        }
    }
    static void bfs(int start, int[] vis, ArrayList<Integer>[] graph) {
        // Queue, Vis, bfs
        ArrayList<Integer> BFS = new ArrayList<>();
        Queue<Integer> q = new ArrayDeque<>();
        vis[start] = 1;
        q.add(start);
        BFS.add(start);
        while(!q.isEmpty()) {
            int node = q.poll();
            for(Integer adj : graph[node]) {
                if(vis[adj] != 1) {
                    vis[adj] = 1;
                    q.add(adj);
                    BFS.add(adj);
                }
            }
        }

        for(Integer trav : BFS) {
            System.out.print(trav + " ");
        }

    }
    static void createViaAdjList() {
        int v = sc.nextInt();
        ArrayList<Integer>[] graph = new ArrayList[v];
        for(int i = 0;i< graph.length;i++) {
            graph[i] = new ArrayList<>();
        }
        int edges = sc.nextInt();
        for(int i = 0;i<edges;i++) {
            int v1 = sc.nextInt();
            int v2 = sc.nextInt();
            graph[v1].add(v2);
            graph[v2].add(v1);
        }
        System.out.println("BFS: ");
        int[] visBfs = new int[v];
        for(int i = 0;i<v;i++)
            if(visBfs[i] != 1)
                bfs(i, visBfs, graph);

        System.out.println("\nDFS: ");
        int[] visDfs = new int[v];
        for(int i = 0;i<v;i++)
            if(visDfs[i] != 1)
                dfs(i, visDfs, graph);
//        pPrint(graph);
    }
    static void createViaMatrix() {
        int v = sc.nextInt();
        int[][] graph = new int[v][v];
        for(int i = 0;i<v;i++) {
            for(int j = 0;j<v;j++) {
                graph[i][j] = sc.nextInt();
            }
        }
        pPrint(graph);
    }
    static void pPrint(ArrayList<Integer>[] graph) {
        for(int i = 0;i<graph.length;i++) {
            System.out.print(i + "-> ");
            for(Integer v : graph[i]) {
                System.out.print(v + " ");
            }
        }
    }
    static void pPrint(int[][] graph) {
        for(int i = 0;i<graph.length;i++) {
            System.out.print(i + "-> ");
            for(int j = 0;j< graph.length;j++) {
                if(graph[i][j] == 1) {
                    System.out.print(j + " ");
                }
            }
            System.out.println();
        }
    }
};

public class Graph {
    public static void main(String[] args) {
        GraphImpl.createViaAdjList();
//        GraphImpl.createViaMatrix();
    }
}
