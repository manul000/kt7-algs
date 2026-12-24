import java.io.*;
import java.util.*;

// Отрицательные рёбра — алгоритм Беллмана — Форда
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

        PrintWriter out = new PrintWriter(System.out);
        for (int i = 1; i <= n; i++) {
            if (i > 1) out.print(' ');
            out.print(dist[i] == INF ? "INF" : Long.toString(dist[i]));
        }
        out.println();
        out.flush();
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
