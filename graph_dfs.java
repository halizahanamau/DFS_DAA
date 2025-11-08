package unsa;
//Member:
//Fadhilah Hana G.F (L0124012)
//Haliza Hana M (L0124017)
//Jelita Kustyara N.S (L0124020)

// Java program to print DFS traversal
// from a given graph
import java.util.*;
class Graph {
    private int V;

    // Array of lists for
    // Adjacency List Representation
    private LinkedList<Integer> adj[];

    // Constructor
    @SuppressWarnings("unchecked") Graph(int v)
    {
        V = v;
        adj = new LinkedList[v];
        for (int i = 0; i < v; ++i)
            adj[i] = new LinkedList();
    }

    // Function to add an edge into the graph
    void addEdge(int v, int w)
    {
        // Add w to v's list.
        adj[v].add(w);
    }

    // A function used by DFS
    void DFSUtil(int v, boolean visited[])
    {
        // Mark the current node as visited and print it
        visited[v] = true;
        System.out.print(v + " ");

        // Recur for all the vertices adjacent to this
        // vertex
        Iterator<Integer> i = adj[v].listIterator();
        while (i.hasNext()) {
            int n = i.next();
            if (!visited[n])
                DFSUtil(n, visited);
        }
    }

    // The function to do DFS traversal.

    void DFS(int v)
    {
        // Mark all the vertices as
        boolean visited[] = new boolean[V];

        // Call the recursive helper
        DFSUtil(v, visited);
    }

    // Driver Code
    public static void main(String args[])
    {
        Graph g = new Graph(9);

        g.addEdge(1, 2);
        g.addEdge(1, 3);
        g.addEdge(2, 4);
        g.addEdge(2, 5);
        g.addEdge(6, 3);
        g.addEdge(3, 7);
        g.addEdge(4, 8);
        g.addEdge(8, 5);
        g.addEdge(8, 6);
        g.addEdge(8, 7);

        Graph h = new Graph(9);

        h.addEdge(1, 2);
        h.addEdge(1, 3);
        h.addEdge(2, 3);
        h.addEdge(2, 4);
        h.addEdge(2, 5);
        h.addEdge(3, 6);
        h.addEdge(3, 7);
        h.addEdge(8, 4);
        h.addEdge(8, 5);
        h.addEdge(6, 8);
        h.addEdge(7, 8);

        System.out.println(
            "Following is Depth First Traversal "
            + "(starting from vertex 1)");

        // Function call
        g.DFS(1);
        System.out.println(
            "\nFollowing is Depth First Traversal "
            + "(starting from vertex 2)");
        h.DFS(1);
    }
} 
