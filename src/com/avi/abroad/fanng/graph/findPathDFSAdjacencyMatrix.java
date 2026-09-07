package com.avi.abroad.fanng.graph;

import java.util.Arrays;

public class findPathDFSAdjacencyMatrix {
    public static void main(String[] args) {
        int n = 3;
        int[][] edges = {{0, 1}, {1, 2}, {2, 0}};
        boolean validPath = findValidPath(0, 2, edges, 3);
        System.out.println(validPath);
    }

    public static boolean findValidPath(int src, int dest, int[][] edges, int n) {
        boolean[] vis = new boolean[n];
        boolean[][] graph = new boolean[n][n];
        for (boolean[] row : graph) {
            Arrays.fill(row, false);
        }

        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];
            graph[u][v] = true;
            graph[v][u] = true;
        }
        return dfsHelper(src, dest, graph, vis, n);
    }

    public static boolean dfsHelper(int src, int dest, boolean[][] graph, boolean[] vis, int n) {
        if (src == dest)
            return true;
        vis[src] = true;
        for (int i = 0; i < n; i++) {
            if (graph[src][i] && !vis[i]) {
                dfsHelper(i, dest, graph, vis, n);
                return true;
            }
        }
        return false;
    }
}
