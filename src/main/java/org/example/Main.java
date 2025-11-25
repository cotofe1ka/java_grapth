package org.example;
import org.example.Graph;

import java.util.Scanner;
import java.util.Scanner;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Graph<String> graph = null;
        boolean running = true;

        System.out.println("=== GRAPH IMPLEMENTATION ===");

        while (running) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Create graph");
            System.out.println("2. Add vertex");
            System.out.println("3. Add edge");
            System.out.println("4. Remove vertex");
            System.out.println("5. Remove edge");
            System.out.println("6. Get adjacent");
            System.out.println("7. DFS");
            System.out.println("8. BFS");
            System.out.println("9. Print graph");
            System.out.println("0. Exit");
            System.out.print("Choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    graph = createGraph(scanner);
                    break;

                case 2:
                    addVertex(scanner, graph);
                    break;

                case 3:
                    addEdge(scanner, graph);
                    break;

                case 4:
                    removeVertex(scanner, graph);
                    break;

                case 5:
                    removeEdge(scanner, graph);
                    break;

                case 6:
                    getAdjacent(scanner, graph);
                    break;

                case 7:
                    dfsTraversal(scanner, graph);
                    break;

                case 8:
                    bfsTraversal(scanner, graph);
                    break;

                case 9:
                    printGraph(graph);
                    break;

                case 0:
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }

        scanner.close();
    }

    private static Graph<String> createGraph(Scanner scanner) {
        System.out.print("Directed graph? (true/false): ");
        boolean isDirected = scanner.nextBoolean();
        scanner.nextLine();
        Graph<String> newGraph = new Graph<>(isDirected);
        System.out.println("Graph created!");
        return newGraph;
    }

    private static void addVertex(Scanner scanner, Graph<String> graph) {
        if (graph == null) {
            System.out.println("Create graph first!");
            return;
        }
        System.out.print("Vertex name: ");
        String vertex = scanner.nextLine();
        graph.addVertex(vertex);
        System.out.println("Vertex added!");
    }

    private static void addEdge(Scanner scanner, Graph<String> graph) {
        if (graph == null) {
            System.out.println("Create graph first!");
            return;
        }
        System.out.print("From vertex: ");
        String from = scanner.nextLine();
        System.out.print("To vertex: ");
        String to = scanner.nextLine();
        System.out.print("Weight: ");
        int weight = scanner.nextInt();
        scanner.nextLine();
        graph.addEdge(from, to, weight);
        System.out.println("Edge added!");
    }

    private static void removeVertex(Scanner scanner, Graph<String> graph) {
        if (graph == null) {
            System.out.println("Create graph first!");
            return;
        }
        System.out.print("Vertex to remove: ");
        String vertex = scanner.nextLine();
        graph.removeVertex(vertex);
        System.out.println("Vertex removed!");
    }

    private static void removeEdge(Scanner scanner, Graph<String> graph) {
        if (graph == null) {
            System.out.println("Create graph first!");
            return;
        }
        System.out.print("From vertex: ");
        String from = scanner.nextLine();
        System.out.print("To vertex: ");
        String to = scanner.nextLine();
        graph.removeEdge(from, to);
        System.out.println("Edge removed!");
    }

    private static void getAdjacent(Scanner scanner, Graph<String> graph) {
        if (graph == null) {
            System.out.println("Create graph first!");
            return;
        }
        System.out.print("Vertex: ");
        String vertex = scanner.nextLine();
        Graph.MyList<String> adjacent = graph.getAdjacent(vertex);
        System.out.print("Adjacent to " + vertex + ": ");
        for (int i = 0; i < adjacent.size(); i++) {
            System.out.print(adjacent.get(i) + " ");
        }
        System.out.println();
    }

    private static void dfsTraversal(Scanner scanner, Graph<String> graph) {
        if (graph == null) {
            System.out.println("Create graph first!");
            return;
        }
        System.out.print("Start vertex: ");
        String start = scanner.nextLine();
        graph.dfs(start);
    }

    private static void bfsTraversal(Scanner scanner, Graph<String> graph) {
        if (graph == null) {
            System.out.println("Create graph first!");
            return;
        }
        System.out.print("Start vertex: ");
        String start = scanner.nextLine();
        graph.bfs(start);
    }

    private static void printGraph(Graph<String> graph) {
        if (graph == null) {
            System.out.println("Create graph first!");
            return;
        }
        graph.printGraph();
    }
}