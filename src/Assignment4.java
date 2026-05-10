/*

Assignment 4 – Graphs


Student: YOUR NAME
Course: ADS


TASK 1 — DFS Traversal


Graph adjacency lists:

A: C B D
B: A C E G
C: A B D
D: C A
E: G F B
F: G E
G: F B

DFS starting from A:

Traversal order:
A → C → B → E → G → F → D

Detailed trace:
A visits C
C visits B
B visits E
E visits G
G visits F
F has no unvisited neighbors
Backtrack to G
Backtrack to E
Backtrack to B
Backtrack to C
C visits D
D has no unvisited neighbors
DFS completed



TASK 2 — BFS Traversal


BFS starting from A:

Traversal order:
A → C → B → D → E → G → F

Detailed trace:

Start queue: [A]

Visit A
Enqueue: C, B, D

Visit C

Visit B
Enqueue: E, G

Visit D

Visit E
Enqueue: F

Visit G

Visit F

BFS completed



TASK 4 — Shortest Path


Possible paths from Edinburgh to Dundee:

1)
Edinburgh → Perth → Dundee
Distance = 100 + 60 = 160

2)
Edinburgh → Stirling → Perth → Dundee
Distance = 50 + 40 + 60 = 150

Shortest Path:
Edinburgh → Stirling → Perth → Dundee

Total shortest distance = 150


TASK 3 & TASK 5 — JAVA IMPLEMENTATION

*/

import java.util.*;

public class Assignment4 {

    //
    // GRAPH FOR DFS & BFS
    //

    static Map<String, List<String>> graph = new HashMap<>();


    //
    // GRAPH FOR DIJKSTRA
    //

    static class Node {

        String city;
        int distance;

        Node(String city, int distance) {

            this.city = city;
            this.distance = distance;
        }
    }

    static Map<String, List<Node>> roads = new HashMap<>();


    //
    // DFS ALGORITHM
    //

    static void dfs(String start, Set<String> visited) {

        visited.add(start);

        System.out.print(start + " ");

        for (String neighbor : graph.get(start)) {

            if (!visited.contains(neighbor)) {

                dfs(neighbor, visited);
            }
        }
    }


    //
    // BFS ALGORITHM
    //

    static void bfs(String start) {

        Set<String> visited = new HashSet<>();

        Queue<String> queue = new LinkedList<>();

        visited.add(start);

        queue.add(start);

        while (!queue.isEmpty()) {

            String vertex = queue.poll();

            System.out.print(vertex + " ");

            for (String neighbor : graph.get(vertex)) {

                if (!visited.contains(neighbor)) {

                    visited.add(neighbor);

                    queue.add(neighbor);
                }
            }
        }
    }


    //
    // DIJKSTRA ALGORITHM
    //

    static void dijkstra(String start) {

        Map<String, Integer> distances = new HashMap<>();

        PriorityQueue<Node> pq =
                new PriorityQueue<>(Comparator.comparingInt(n -> n.distance));

        for (String city : roads.keySet()) {

            distances.put(city, Integer.MAX_VALUE);
        }

        distances.put(start, 0);

        pq.add(new Node(start, 0));

        while (!pq.isEmpty()) {

            Node current = pq.poll();

            for (Node neighbor : roads.get(current.city)) {

                int newDistance =
                        distances.get(current.city) + neighbor.distance;

                if (newDistance < distances.get(neighbor.city)) {

                    distances.put(neighbor.city, newDistance);

                    pq.add(new Node(neighbor.city, newDistance));
                }
            }
        }

        System.out.println("\nShortest distances from Edinburgh:");

        for (String city : distances.keySet()) {

            System.out.println(city + " : " + distances.get(city));
        }
    }


    //
    // MAIN METHOD
    //

    public static void main(String[] args) {

        //
        // GRAPH INITIALIZATION FOR DFS & BFS
        //

        graph.put("A", Arrays.asList("C", "B", "D"));
        graph.put("B", Arrays.asList("A", "C", "E", "G"));
        graph.put("C", Arrays.asList("A", "B", "D"));
        graph.put("D", Arrays.asList("C", "A"));
        graph.put("E", Arrays.asList("G", "F", "B"));
        graph.put("F", Arrays.asList("G", "E"));
        graph.put("G", Arrays.asList("F", "B"));


        //
        // GRAPH INITIALIZATION FOR DIJKSTRA
        //

        roads.put("Edinburgh", Arrays.asList(
                new Node("Stirling", 50),
                new Node("Perth", 100),
                new Node("Glasgow", 70)
        ));

        roads.put("Stirling", Arrays.asList(
                new Node("Edinburgh", 50),
                new Node("Perth", 40),
                new Node("Glasgow", 50)
        ));

        roads.put("Perth", Arrays.asList(
                new Node("Stirling", 40),
                new Node("Dundee", 60),
                new Node("Edinburgh", 100)
        ));

        roads.put("Dundee", Arrays.asList(
                new Node("Perth", 60)
        ));

        roads.put("Glasgow", Arrays.asList(
                new Node("Edinburgh", 70),
                new Node("Stirling", 50)
        ));


        //
        // TASK 3 OUTPUT — DFS & BFS
        //

        System.out.println("=================================================");
        System.out.println("TASK 3 — DFS IMPLEMENTATION");
        System.out.println("=================================================");

        System.out.print("DFS Traversal: ");

        dfs("A", new HashSet<>());

        System.out.println("\n");


        System.out.println("=================================================");
        System.out.println("TASK 3 — BFS IMPLEMENTATION");
        System.out.println("=================================================");

        System.out.print("BFS Traversal: ");

        bfs("A");

        System.out.println("\n");


        //
        // TASK 5 OUTPUT — DIJKSTRA
        //

        System.out.println("=================================================");
        System.out.println("TASK 5 — DIJKSTRA IMPLEMENTATION");
        System.out.println("=================================================");

        dijkstra("Edinburgh");
    }
}