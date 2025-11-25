
package org.example;

import java.util.*;

class Graph<V> {
    private static class Edge<V> {
        V to;
        int weight;
        Edge(V to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    private static class EdgeList<V> {
        private Edge<V>[] edges;
        private int edgeCount;

        @SuppressWarnings("unchecked")
        EdgeList() {
            this.edges = new Edge[4];
            this.edgeCount = 0;
        }

        void addEdge(Edge<V> edge) {
            if (edgeCount == edges.length) resize();
            edges[edgeCount++] = edge;
        }

        void removeEdge(V to) {
            for (int i = 0; i < edgeCount; i++) {
                if (edges[i].to.equals(to)) {
                    for (int j = i; j < edgeCount - 1; j++) {
                        edges[j] = edges[j + 1];
                    }
                    edges[--edgeCount] = null;
                    break;
                }
            }
        }

        boolean contains(V to) {
            for (int i = 0; i < edgeCount; i++) {
                if (edges[i].to.equals(to)) return true;
            }
            return false;
        }

        int size() { return edgeCount; }

        Edge<V> get(int index) {
            if (index < 0 || index >= edgeCount) return null;
            return edges[index];
        }

        @SuppressWarnings("unchecked")
        private void resize() {
            Edge<V>[] newArray = new Edge[edges.length * 2];
            for (int i = 0; i < edgeCount; i++) newArray[i] = edges[i];
            edges = newArray;
        }
    }

    private static class KeyValuePair<K, V> {
        K key;
        V value;
        KeyValuePair(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private static class Stack<T> {
        private T[] array;
        private int top;

        @SuppressWarnings("unchecked")
        Stack(int capacity) {
            this.array = (T[]) new Object[capacity];
            this.top = -1;
        }

        void push(T item) {
            if (top == array.length - 1) resize();
            array[++top] = item;
        }

        T pop() {
            if (top == -1) return null;
            T item = array[top];
            array[top--] = null;
            return item;
        }

        boolean isEmpty() { return top == -1; }

        @SuppressWarnings("unchecked")
        private void resize() {
            T[] newArray = (T[]) new Object[array.length * 2];
            for (int i = 0; i <= top; i++) newArray[i] = array[i];
            array = newArray;
        }
    }

    private static class Queue<T> {
        private T[] array;
        private int front, rear, count;

        @SuppressWarnings("unchecked")
        Queue(int capacity) {
            this.array = (T[]) new Object[capacity];
            this.front = 0;
            this.rear = -1;
            this.count = 0;
        }

        void enqueue(T item) {
            if (count == array.length) resize();
            rear = (rear + 1) % array.length;
            array[rear] = item;
            count++;
        }

        T dequeue() {
            if (count == 0) return null;
            T item = array[front];
            array[front] = null;
            front = (front + 1) % array.length;
            count--;
            return item;
        }

        boolean isEmpty() { return count == 0; }

        @SuppressWarnings("unchecked")
        private void resize() {
            T[] newArray = (T[]) new Object[array.length * 2];
            for (int i = 0; i < count; i++) {
                newArray[i] = array[(front + i) % array.length];
            }
            array = newArray;
            front = 0;
            rear = count - 1;
        }
    }

    public static class MyList<V> {
        private Object[] elements;
        private int size;

        @SuppressWarnings("unchecked")
        public MyList() {
            this.elements = new Object[10];
            this.size = 0;
        }

        public void add(V element) {
            if (size == elements.length) resize();
            elements[size++] = element;
        }

        @SuppressWarnings("unchecked")
        public V get(int index) {
            return (index < 0 || index >= size) ? null : (V) elements[index];
        }

        public int size() { return size; }

        @SuppressWarnings("unchecked")
        private void resize() {
            Object[] newArray = new Object[elements.length * 2];
            for (int i = 0; i < size; i++) newArray[i] = elements[i];
            elements = newArray;
        }
    }

    private KeyValuePair<V, EdgeList<V>>[] adjacencyArray;
    private int size;
    private boolean isDirected;
    private static final int INITIAL_CAPACITY = 16;

    @SuppressWarnings("unchecked")
    public Graph(boolean isDirected) {
        this.adjacencyArray = new KeyValuePair[INITIAL_CAPACITY];
        this.size = 0;
        this.isDirected = isDirected;
    }

    public void addVertex(V v) {
        if (containsVertex(v)) return;
        if (size == adjacencyArray.length) resizeAdjacencyArray();
        adjacencyArray[size++] = new KeyValuePair<>(v, new EdgeList<V>());
    }

    public void addEdge(V from, V to, int weight) {
        addVertex(from);
        addVertex(to);
        EdgeList<V> fromEdges = getEdgeList(from);
        if (fromEdges != null && !fromEdges.contains(to)) {
            fromEdges.addEdge(new Edge<>(to, weight));
        }
        if (!isDirected) {
            EdgeList<V> toEdges = getEdgeList(to);
            if (toEdges != null && !toEdges.contains(from)) {
                toEdges.addEdge(new Edge<>(from, weight));
            }
        }
    }

    public void removeVertex(V v) {
        for (int i = 0; i < size; i++) {
            if (adjacencyArray[i] != null && !adjacencyArray[i].key.equals(v)) {
                adjacencyArray[i].value.removeEdge(v);
            }
        }
        for (int i = 0; i < size; i++) {
            if (adjacencyArray[i] != null && adjacencyArray[i].key.equals(v)) {
                for (int j = i; j < size - 1; j++) {
                    adjacencyArray[j] = adjacencyArray[j + 1];
                }
                adjacencyArray[--size] = null;
                break;
            }
        }
    }

    public void removeEdge(V from, V to) {
        EdgeList<V> fromEdges = getEdgeList(from);
        if (fromEdges != null) fromEdges.removeEdge(to);
        if (!isDirected) {
            EdgeList<V> toEdges = getEdgeList(to);
            if (toEdges != null) toEdges.removeEdge(from);
        }
    }

    public MyList<V> getAdjacent(V v) {
        MyList<V> adjacent = new MyList<>();
        EdgeList<V> edges = getEdgeList(v);
        if (edges != null) {
            for (int i = 0; i < edges.size(); i++) {
                adjacent.add(edges.get(i).to);
            }
        }
        return adjacent;
    }

    public void dfs(V start) {
        if (!containsVertex(start)) {
            System.out.println("Vertex not found: " + start);
            return;
        }
        Stack<V> stack = new Stack<>(size);
        boolean[] visited = new boolean[size];
        int startIndex = getVertexIndex(start);
        visited[startIndex] = true;
        stack.push(start);
        System.out.print("DFS: ");
        while (!stack.isEmpty()) {
            V current = stack.pop();
            System.out.print(current + " ");
            EdgeList<V> edges = getEdgeList(current);
            if (edges != null) {
                for (int i = edges.size() - 1; i >= 0; i--) {
                    V neighbor = edges.get(i).to;
                    int idx = getVertexIndex(neighbor);
                    if (idx != -1 && !visited[idx]) {
                        visited[idx] = true;
                        stack.push(neighbor);
                    }
                }
            }
        }
        System.out.println();
    }

    public void bfs(V start) {
        if (!containsVertex(start)) {
            System.out.println("Vertex not found: " + start);
            return;
        }
        Queue<V> queue = new Queue<>(size);
        boolean[] visited = new boolean[size];
        int startIndex = getVertexIndex(start);
        visited[startIndex] = true;
        queue.enqueue(start);
        System.out.print("BFS: ");
        while (!queue.isEmpty()) {
            V current = queue.dequeue();
            System.out.print(current + " ");
            EdgeList<V> edges = getEdgeList(current);
            if (edges != null) {
                for (int i = 0; i < edges.size(); i++) {
                    V neighbor = edges.get(i).to;
                    int idx = getVertexIndex(neighbor);
                    if (idx != -1 && !visited[idx]) {
                        visited[idx] = true;
                        queue.enqueue(neighbor);
                    }
                }
            }
        }
        System.out.println();
    }

    public void printGraph() {
        System.out.println("Graph (" + (isDirected ? "directed" : "undirected") + "):");
        for (int i = 0; i < size; i++) {
            System.out.print(adjacencyArray[i].key + " -> ");
            EdgeList<V> edges = adjacencyArray[i].value;
            for (int j = 0; j < edges.size(); j++) {
                Edge<V> edge = edges.get(j);
                System.out.print("(" + edge.to + ",w:" + edge.weight + ") ");
            }
            System.out.println();
        }
    }

    private boolean containsVertex(V v) {
        return getVertexIndex(v) != -1;
    }

    private int getVertexIndex(V v) {
        for (int i = 0; i < size; i++) {
            if (adjacencyArray[i] != null && adjacencyArray[i].key.equals(v)) {
                return i;
            }
        }
        return -1;
    }

    private EdgeList<V> getEdgeList(V v) {
        for (int i = 0; i < size; i++) {
            if (adjacencyArray[i] != null && adjacencyArray[i].key.equals(v)) {
                return adjacencyArray[i].value;
            }
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    private void resizeAdjacencyArray() {
        KeyValuePair<V, EdgeList<V>>[] newArray = new KeyValuePair[adjacencyArray.length * 2];
        for (int i = 0; i < size; i++) newArray[i] = adjacencyArray[i];
        adjacencyArray = newArray;
    }
}