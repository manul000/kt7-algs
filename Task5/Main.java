import java.io.*;
import java.util.*;

// Отрицательные циклы и достижимые из них вершины
public class Main {
    static final long INF = Long.MAX_VALUE;
    record Edge(int from, int to, int weight) {}

    public static void main(String[] args) throws IOException {
        int n = read(), m = read(), s = read();

        Edge[] edges = new Edge[m];
        for (int i = 0; i < m; i++) edges[i] = new Edge(read(), read(), read());
        long[] dist = new long[n + 1];
        Arrays.fill(dist, INF);
        dist[s] = 0;

        for (int i = 1; i < n; i++) {
            boolean changed = false;
            for (Edge e : edges) {
                if (dist[e.from] == INF) continue;
                long cost = dist[e.from] + e.weight;
                if (cost < dist[e.to]) {
                    dist[e.to] = cost;
                    changed = true;
                }
            }
            if (!changed) break;
        }

        boolean[] bad = new boolean[n + 1];
        for (Edge e : edges) {
            if (dist[e.from] != INF && dist[e.from] + e.weight < dist[e.to]) bad[e.to] = true;
        }
        for (int i = 1; i < n; i++) {
            for (Edge e : edges) if (bad[e.from]) bad[e.to] = true;
        }
        for (int i = 1; i <= n; i++) {
            if (bad[i]) System.out.println("-");
            else if (dist[i] == INF) System.out.println("*");
            else System.out.println(dist[i]);
        }
    }

    private static final BufferedInputStream input = new BufferedInputStream(System.in);

    static long number() throws IOException {
        int c;
        do {
            c = input.read();
            if (c == -1) throw new EOFException();
        } while (c <= 32);
        boolean negative = c == '-';
        if (negative) c = input.read();
        long x = 0;
        while (c >= '0' && c <= '9') {
            x = x * 10 + c - '0';
            c = input.read();
        }
        return negative ? -x : x;
    }

    static int read() throws IOException {
        return (int) number();
    }
}
