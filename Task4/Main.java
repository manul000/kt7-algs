import java.io.*;
import java.util.*;

// Купон на дорогу — два состояния для каждой вершины
public class Main {
    static final long INF = Long.MAX_VALUE;

    record Edge(int to, int weight) {}
    record State(int vertex, long cost) {}

    public static void main(String[] args) throws IOException {
        int n = read(), m = read(), s = read(), t = read();

        List<List<Edge>> graph = new ArrayList<>();
        for (int i = 0; i <= n; i++) graph.add(new ArrayList<>());
        long[] dist = new long[2 * n + 1];
        Arrays.fill(dist, INF);
        PriorityQueue<State> queue = new PriorityQueue<>(Comparator.comparingLong(State::cost));
        dist[s] = 0;
        queue.add(new State(s, 0));
        for (int i = 0; i < m; i++) {
            int u = read(), v = read(), w = read();
            graph.get(u).add(new Edge(v, w));
        }

        // Вершина u+n означает, что купон уже потрачен.
        while (!queue.isEmpty()) {
            State cur = queue.remove();
            int u = cur.vertex;
            if (cur.cost != dist[u]) continue;
            boolean used = u > n;
            for (Edge e : graph.get(used ? u - n : u)) {
                int v = used ? e.to + n : e.to;
                long cost = cur.cost + e.weight;
                if (cost < dist[v]) {
                    dist[v] = cost;
                    queue.add(new State(v, cost));
                }
                if (!used) {
                    cost = cur.cost + e.weight / 2;
                    if (cost < dist[v + n]) {
                        dist[v + n] = cost;
                        queue.add(new State(v + n, cost));
                    }
                }
            }
        }
        long answer = Math.min(dist[t], dist[t + n]);
        System.out.println(answer == INF ? -1 : answer);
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
