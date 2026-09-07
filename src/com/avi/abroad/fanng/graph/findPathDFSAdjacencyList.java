package com.avi.abroad.fanng.graph;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class findPathDFSAdjacencyList {
    public static void main(String[] args) {
        int nodes =3 ;
        int[][] edges = {{0,1},{1,2},{2,0}};
        boolean pathExist = validPath(nodes, edges , 0, 2);
        System.out.println(pathExist);
    }


    public static boolean dfsHelper(Map<Integer, List<Integer>> graph, int s, int d, boolean[] vis) {
        if (s == d) return true;
        vis[s] = true;

        // Use getOrDefault to avoid NullPointerException if a node has no neighbors
        for (int neighbour : graph.getOrDefault(s, new ArrayList<>())) {
            if (!vis[neighbour]) {
                // Only return true if a path is actually found; otherwise, continue searching other neighbors
                if (dfsHelper(graph, neighbour, d, vis)) return true;
            }
        }
        return false;
    }
    public static boolean  validPath(int n , int[][] edges,int source, int destination){
        Map<Integer, List<Integer>> graph= new HashMap<>();
        boolean[] vis = new boolean[n];
        for (int[] edge:edges ){
            int u = edge[0];
            int v= edge[1];
            // Building an undirected graph
            graph.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
            graph.computeIfAbsent(v, k -> new ArrayList<>()).add(u);
        }
     /* below is same what we did above but in one line
       if (!graph.containsKey(u)) {
            graph.put(u, new ArrayList<>());
        }
        graph.get(u).add(v);return*/

        return dfsHelper(graph,source,destination, vis);

    }
}

