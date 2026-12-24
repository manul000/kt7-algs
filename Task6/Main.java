import java.io.*;
import java.util.*;

// Кратчайшие маршруты с ограничением на число рёбер
public class Main {
    static final long INF = Long.MAX_VALUE;
    record Edge(int from, int to, int weight) {}

    public static void main(String[] args) throws IOException {
        final int MOD = 1_000_000_007;
        int n = read(), m = read(), s = read(), t = read(), k = read();

        Edge[] edges = new Edge[m];
        for (int i = 0; i < m; i++) edges[i] = new Edge(read(), read(), read());
        long[] dist = new long[n + 1];
        Arrays.fill(dist, INF);
        dist[s] = 0;

        int[] ways = new int[n + 1];
        ways[s] = 1;
        long best = dist[t];
        int count = ways[t];
        for (int len = 1; len <= k; len++) {
            // В новый слой попадают только пути ровно из len рёбер.
            long[] next = new long[n + 1];
            Arrays.fill(next, INF);
            int[] counts = new int[n + 1];
            for (Edge e : edges) {
                if (dist[e.from] == INF) continue;
                long cost = dist[e.from] + e.weight;
                if (cost < next[e.to]) {
                    next[e.to] = cost;
                    counts[e.to] = ways[e.from];
                } else if (cost == next[e.to]) {
                    counts[e.to] = (counts[e.to] + ways[e.from]) % MOD;
                }
            }
            dist = next;
            ways = counts;
            if (dist[t] < best) {
                best = dist[t];
                count = ways[t];
            } else if (dist[t] == best) count = (count + ways[t]) % MOD;
        }
        System.out.println(best == INF ? "IMPOSSIBLE" : best + " " + count);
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
