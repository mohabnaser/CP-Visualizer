import java.util.*;

public class Algorithms {

    // BFS
    static void bfs() {
        UI.header("BFS -- Breadth-First Search", C.GRN,
            "O(V+E)", "O(V)", "FIFO Queue", "8 nodes, unweighted | path: 0->4");

        Graph.State[] st = new Graph.State[Graph.N];
        Arrays.fill(st, Graph.State.UNVISITED);
        int[] par = new int[Graph.N];
        Arrays.fill(par, -1);
        int ops = 0, vis = 0;
        Queue<Integer> q = new LinkedList<>();
        Set<String> pe = new HashSet<>();

        q.add(0);
        st[0] = Graph.State.QUEUED;
        Util.step(st, null, ops, vis, "Queue", q.toString(),
            "Source " + Util.fn(0, C.GRN) + " enqueued.", false, pe);

        while (!q.isEmpty()) {
            int u = q.poll();
            st[u] = Graph.State.CURRENT;
            ops++;
            Util.step(st, null, ops, vis, "Queue", q.toString(),
                "Dequeue " + Util.fn(u, C.YLW) + " -> exploring neighbors...", false, pe);
            st[u] = Graph.State.VISITED;
            vis++;
            for (int v = 0; v < Graph.N; v++) {
                if (Graph.ADJ[u][v] > 0 && st[v] == Graph.State.UNVISITED) {
                    st[v] = Graph.State.QUEUED;
                    par[v] = u;
                    ops++;
                    q.add(v);
                    Util.step(st, null, ops, vis, "Queue", q.toString(),
                        "Edge " + Util.edge(u, v, 0, false) + " -> enqueue " + Util.fn(v, C.BLU), false, pe);
                }
            }
            Util.step(st, null, ops, vis, "Queue", q.toString(),
                "Node " + Util.fn(u, C.GRN) + " fully explored.", false, pe);
        }

        List<Integer> path = new ArrayList<>();
        int cur = 4;
        while (cur != -1) { path.add(0, cur); cur = par[cur]; }
        for (int n : path) st[n] = Graph.State.PATH;
        for (int i = 0; i < path.size()-1; i++)
            pe.add(Util.edgeKey(path.get(i), path.get(i+1)));

        Util.step(st, null, ops, vis, "Queue", "empty",
            C.MAG + C.BOLD + "Shortest path 0->4: " + C.R + Util.pathStr(path, true)
            + C.GRY + "  (hops=" + (path.size()-1) + ")" + C.R, false, pe);

        UI.done(C.GRN, "BFS Complete!",
            "Path: " + Util.pathStr(path, false) + " | hops=" + (path.size()-1) + " | ops=" + ops);
    }

    // DFS
    static void dfs() {
        UI.header("DFS -- Depth-First Search", C.CYN,
            "O(V+E)", "O(V)", "LIFO Stack", "8 nodes, unweighted");

        Graph.State[] st = new Graph.State[Graph.N];
        Arrays.fill(st, Graph.State.UNVISITED);
        int ops = 0, vis = 0;
        Deque<Integer> stk = new ArrayDeque<>();
        Set<String> empty = new HashSet<>();

        stk.push(0);
        st[0] = Graph.State.QUEUED;
        Util.step(st, null, ops, vis, "Stack", Util.stackStr(stk),
            "Push source " + Util.fn(0, C.CYN) + " onto stack.", false, empty);

        while (!stk.isEmpty()) {
            int u = stk.pop();
            if (st[u] == Graph.State.VISITED) continue;
            st[u] = Graph.State.CURRENT;
            ops++;
            Util.step(st, null, ops, vis, "Stack", Util.stackStr(stk),
                "Pop " + Util.fn(u, C.YLW) + " -> processing.", false, empty);
            st[u] = Graph.State.VISITED;
            vis++;
            for (int v = Graph.N-1; v >= 0; v--) {
                if (Graph.ADJ[u][v] > 0 && st[v] == Graph.State.UNVISITED) {
                    stk.push(v);
                    st[v] = Graph.State.QUEUED;
                    ops++;
                    Util.step(st, null, ops, vis, "Stack", Util.stackStr(stk),
                        "Push " + Util.fn(v, C.BLU) + " (from " + Util.fn(u, C.CYN) + ")", false, empty);
                }
            }
        }
        UI.done(C.CYN, "DFS Complete!", vis + " nodes visited | " + ops + " ops");
    }

    // Dijkstra
    static void dijkstra() {
        UI.header("Dijkstra -- Shortest Path", C.YLW,
            "O((V+E)logV)", "O(V)", "Min-Heap PQ", "Source: 0  -->  Target: 4");

        int[] dist = new int[Graph.N];
        Arrays.fill(dist, Integer.MAX_VALUE / 2);
        int[] par = new int[Graph.N];
        Arrays.fill(par, -1);
        Graph.State[] st = new Graph.State[Graph.N];
        Arrays.fill(st, Graph.State.UNVISITED);
        boolean[] fin = new boolean[Graph.N];
        dist[0] = 0;
        int ops = 0, fc = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.add(new int[]{0, 0});
        Set<String> empty = new HashSet<>();
        Util.step(st, dist, ops, fc, "PQ", Util.pqStr(pq),
            "dist[0]=0, others=inf. Source enqueued.", true, empty);

        while (!pq.isEmpty()) {
            int[] top = pq.poll();
            int d = top[0], u = top[1];
            if (fin[u]) {
                Util.step(st, dist, ops, fc, "PQ", Util.pqStr(pq),
                    "Node " + Util.fn(u, C.GRY) + " already finalized. Skip.", true, empty);
                continue;
            }
            fin[u] = true;
            st[u] = Graph.State.CURRENT;
            ops++;
            Util.step(st, dist, ops, fc, "PQ", Util.pqStr(pq),
                "Extract-min: " + Util.fn(u, C.YLW) + " (dist=" + d + ") -> finalize.", true, empty);
            st[u] = Graph.State.VISITED;
            fc++;
            for (int v = 0; v < Graph.N; v++) {
                if (Graph.W[u][v] > 0 && !fin[v]) {
                    int nd = dist[u] + Graph.W[u][v];
                    ops++;
                    if (nd < dist[v]) {
                        dist[v] = nd;
                        par[v] = u;
                        st[v] = Graph.State.QUEUED;
                        pq.add(new int[]{nd, v});
                        Util.step(st, dist, ops, fc, "PQ", Util.pqStr(pq),
                            "Relax " + Util.edge(u, v, Graph.W[u][v], true)
                            + ": dist[" + v + "]=" + C.YLW + nd + C.R + " (improved!)", true, empty);
                    }
                }
            }
        }

        Set<String> pe = new HashSet<>();
        List<Integer> path = new ArrayList<>();
        int cur = 4;
        while (cur != -1) { path.add(0, cur); st[cur] = Graph.State.PATH; cur = par[cur]; }
        for (int i = 0; i < path.size()-1; i++)
            pe.add(Util.edgeKey(path.get(i), path.get(i+1)));

        Util.step(st, dist, ops, fc, "PQ", "empty",
            C.MAG + C.BOLD + "Shortest path 0->4: " + C.R + Util.pathStr(path, true)
            + C.GRY + "  cost=" + C.YLW + C.BOLD + dist[4] + C.R, true, pe);

        UI.done(C.YLW, "Dijkstra Complete!",
            "Cost=" + dist[4] + " | Route: " + Util.pathStr(path, false));
    }

    // Binary Search
    static void binarySearch() {
        UI.header("Binary Search", C.MAG,
            "O(log n)", "O(1)", "Array pointers", "n=12  target=35");

        int[] arr = {3, 7, 11, 16, 22, 28, 35, 43, 57, 64, 78, 91};
        int target = 35;
        int lo = 0, hi = arr.length - 1, ops = 0;

        System.out.println(C.BOLD + C.WHT + "\n  Sorted Array:" + C.R
            + " (target = " + C.MAG + C.BOLD + target + C.R + ")");
        Draw.bsArray(arr, -1, -1, -1, 0, arr.length-1);
        Util.enter();

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            ops++;
            Util.clear();
            System.out.println("\n  " + C.BOLD + C.MAG + "Binary Search" + C.R
                + "   Comparison #" + C.YLW + ops + C.R
                + "   Range: [" + C.GRN + lo + C.R + " .. " + C.BLU + hi + C.R + "]");
            System.out.println("  Time=" + C.CYN + "O(log n)" + C.R
                + "   Space=" + C.CYN + "O(1)" + C.R + "\n");
            Draw.bsArray(arr, lo, mid, hi, lo, hi);
            System.out.println("  arr[" + mid + "] = "
                + C.BG_YLW + C.BLK + C.BOLD + " " + arr[mid] + " " + C.R
                + "   vs   target = " + C.MAG + C.BOLD + target + C.R + "\n");

            if (arr[mid] == target) {
                System.out.println("  " + C.GRN + C.BOLD + "FOUND!  " + C.R
                    + "arr[" + mid + "] == " + target);
                Util.enter();
                UI.done(C.MAG, "Binary Search Complete!",
                    "Found at index " + mid + " | Comparisons: " + ops);
                return;
            } else if (arr[mid] < target) {
                System.out.println("  " + C.CYN + "arr[" + mid + "] < target -> discard LEFT. lo=" + (mid+1) + C.R);
                lo = mid + 1;
            } else {
                System.out.println("  " + C.RED + "arr[" + mid + "] > target -> discard RIGHT. hi=" + (mid-1) + C.R);
                hi = mid - 1;
            }
            Util.enter();
        }
        System.out.println(C.RED + "\n  NOT FOUND" + C.R);
        Util.enter();
    }

    // DSU
    static void dsu() {
        UI.header("DSU ", C.BLU,
            "O(a(n))", "O(n)", "Forest of trees", "Path Compression + Union by Rank");

        int n = 8;
        int[] par = new int[n];
        int[] rnk = new int[n];
        for (int i = 0; i < n; i++) par[i] = i;
        int ops = 0;

        dsuStep(par, rnk, new HashSet<>(), ops, "Initial: every node is its own set (root).");

        int[][] unions = {{0,1},{2,3},{4,5},{6,7},{0,2},{4,6},{0,4}};

        for (int[] u : unions) {
            ops++;
            int rx = DSU.find(par, u[0]);
            int ry = DSU.find(par, u[1]);
            if (rx == ry) {
                dsuStep(par, rnk, Set.of(u[0], u[1]), ops,
                    "union(" + Util.fn(u[0], C.CYN) + "," + Util.fn(u[1], C.CYN)
                    + ")  Same set! root=" + rx + ". No action.");
                continue;
            }
            if (rnk[rx] < rnk[ry]) { int tmp = rx; rx = ry; ry = tmp; }
            par[ry] = rx;
            if (rnk[rx] == rnk[ry]) rnk[rx]++;
            dsuStep(par, rnk, Set.of(rx, ry), ops,
                "union(" + Util.fn(u[0], C.CYN) + "," + Util.fn(u[1], C.CYN)
                + ")  parent[" + ry + "]=" + rx + "  rank[" + rx + "]=" + rnk[rx]);
        }

        Util.clear();
        System.out.println("\n  " + C.BOLD + C.MAG + "== DEMO: find(3) with Path Compression ==" + C.R + "\n");
        dsuStep(par, rnk, Set.of(3), ops, "About to call find(3). Tracing path to root...");
        DSU.findCompress(par, 3);
        ops += 2;
        dsuStep(par, rnk, Set.of(3), ops, "Node 3 now points directly to root.");

        UI.done(C.BLU, "DSU Complete!",
            DSU.countSets(par) + " distinct set(s) | " + ops + " ops");
    }

    static void dsuStep(int[] par, int[] rnk, Set<Integer> hl, int ops, String desc) {
        Util.clear();
        System.out.println("\n  " + C.BOLD + C.WHT + "Ops: " + C.R + C.YLW + ops + C.R
            + "   " + C.BOLD + C.WHT + "Sets: " + C.R + C.GRN + DSU.countSets(par) + C.R);
        System.out.println("  " + C.GRY + Util.rule(60) + C.R + "\n");
        Draw.dsuTopology(par, rnk, hl);
        System.out.println();
        Draw.dsuArrays(par, rnk, hl);
        System.out.println("\n  " + C.BOLD + C.WHT + "> " + C.R + desc);
        Util.enter();
    }
}