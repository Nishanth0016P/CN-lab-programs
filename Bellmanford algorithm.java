import java.util.*;

public class BellmanFord {

    static int N;
    static int[][] graph;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        N = sc.nextInt();

        graph = new int[N][N];

        System.out.println("Enter the weight matrix:");
        for (int i = 0; i < N; i++)
            for (int j = 0; j < N; j++)
                graph[i][j] = sc.nextInt();

        System.out.print("Enter source vertex: ");
        int source = sc.nextInt() - 1; // converting to 0-based index

        bellmanFord(source);

        sc.close();
    }

    static void bellmanFord(int src) {

        // Step 1: Distance array to store shortest distances
        int[] dist = new int[N];

        // Step 2: Initialize all distances as infinity
        Arrays.fill(dist, Integer.MAX_VALUE);

        // Step 3: Distance of source vertex is 0
        dist[src] = 0;

        // Step 4: Relax all edges (N-1) times
        // Relaxation means updating distances if a shorter path is found
        for (int i = 1; i < N; i++) {
            for (int u = 0; u < N; u++) {
                for (int v = 0; v < N; v++) {

                    // Check if edge exists and source vertex u is reachable
                    if (graph[u][v] != 0 && dist[u] != Integer.MAX_VALUE) {

                        // Update distance of v if shorter path is found
                        dist[v] = Math.min(dist[v], dist[u] + graph[u][v]);
                    }
                }
            }
        }

        // Step 5: Check for negative weight cycle
        // If we can still reduce distance, a negative cycle exists
        for (int u = 0; u < N; u++) {
            for (int v = 0; v < N; v++) {

                if (graph[u][v] != 0 && dist[u] != Integer.MAX_VALUE &&
                        dist[u] + graph[u][v] < dist[v]) {

                    System.out.println("Negative weight cycle detected.");
                    return;
                }
            }
        }

        // Step 6: Print shortest distances from source
        System.out.println("\nVertex\tDistance from Source");
        for (int i = 0; i < N; i++) {
            System.out.println((i + 1) + "\t\t" + dist[i]);
        }
    }
}
