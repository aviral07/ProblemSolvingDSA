package com.avi.abroad.fanng.graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/*The key intuition: "Have I already cloned this node?"

Imagine you start at node 1.

You create:

        1 → 1'

Then you visit neighbor 2:

        2 → 2'

Then from 2, you see neighbor 1 again.

Now you have a problem.

Should you create another clone?

        1 → 1'
        1 → 1''   ❌

No!

You need to reuse the clone you already created:

        1 → 1'

That's exactly why we need a HashMap.
------------------------------------------------------
 Why can't we just use visited?

This is an important distinction.

In normal graph traversal, you might use:

Set<Node> visited;

because you only care about:

"Have I visited this node?"

But Clone Graph needs more information:

"What is the clone of this node?"

So we need:

Map<Node, Node> map;*/

// Definition for a Node.
class Node {

    public int val;
    public List<Node> neighbors;

    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }

    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }

    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}

public class CloneGraph {

    private Node cloneUtil(Node node, HashMap<Node, Node> map) {

        // Base condition
        if (node == null) {
            return null;
        }

        // Create clone of current node
        Node newNode = new Node(node.val);

        // Store Original -> Clone
        map.put(node, newNode);

        // Clone all neighbors
        for (Node neighbor : node.neighbors) {

            if (!map.containsKey(neighbor)) {

                // Neighbor is not cloned yet
                newNode.neighbors.add(
                        cloneUtil(neighbor, map)
                );

            } else {

                // Neighbor is already cloned
                newNode.neighbors.add(
                        map.get(neighbor)
                );
            }
        }

        return newNode;
    }

    public Node cloneGraph(Node node) {

        HashMap<Node, Node> map = new HashMap<>();

        return cloneUtil(node, map);
    }

    public static void main(String[] args) {

        // Create nodes
        Node node1 = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        Node node4 = new Node(4);

        /*
         * Create graph:
         *
         *       1 ----- 2
         *       |       |
         *       |       |
         *       4 ----- 3
         */

        node1.neighbors.add(node2);
        node1.neighbors.add(node4);

        node2.neighbors.add(node1);
        node2.neighbors.add(node3);

        node3.neighbors.add(node2);
        node3.neighbors.add(node4);

        node4.neighbors.add(node1);
        node4.neighbors.add(node3);

        // Clone graph
        CloneGraph solution = new CloneGraph();

        Node clonedGraph = solution.cloneGraph(node1);

        // Print original graph
        System.out.println("Original Graph:");

        printGraph(node1, new HashSet<>());

        // Print cloned graph
        System.out.println("\nCloned Graph:");

        printGraph(clonedGraph, new HashSet<>());
    }

    public static void printGraph(Node node, HashSet<Node> visited) {

        if (node == null || visited.contains(node)) {
            return;
        }

        visited.add(node);

        System.out.print(node.val + " -> ");

        for (Node neighbor : node.neighbors) {
            System.out.print(neighbor.val + " ");
        }

        System.out.println();

        for (Node neighbor : node.neighbors) {
            printGraph(neighbor, visited);
        }
    }
}