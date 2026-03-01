import java.util.*;

public class Util {

    static Scanner sc = CPVisualizer.sc;

    static void clear() { System.out.print("\033[H\033[2J"); System.out.flush(); }

    static void enter() {
        System.out.print("  " + C.GRY + C.DIM + "[ ENTER -> next ]" + C.R + "  ");
        sc.nextLine();
    }

    static String trunc(String s, int max) {
        return s.length() > max ? s.substring(0, max) + "..." : s;
    }

    static String rule(int n) { return "-".repeat(n); }

    // --- node formatting ---

    static String node(int n, Graph.State[] st) {
        return switch (st[n]) {
            case QUEUED   -> C.BLU + C.BOLD + "[" + n + "]" + C.R;
            case CURRENT  -> C.YLW + C.BOLD + "[" + n + "]" + C.R;
            case VISITED  -> C.GRN + C.BOLD + "[" + n + "]" + C.R;
            case PATH     -> C.MAG + C.BOLD + "[" + n + "]" + C.R;
            default       -> C.GRY +          "[" + n + "]" + C.R;
        };
    }

    static String fn(int n, String col) { return col + C.BOLD + "[" + n + "]" + C.R; }

    static String edge(int u, int v, int w, boolean weighted) {
        if (!weighted)
            return C.GRY + "(" + C.CYN + u + C.GRY + "->" + C.CYN + v + C.GRY + ")" + C.R;
        return C.GRY + "(" + C.CYN + u + C.GRY + "->" + C.CYN + v
             + C.GRY + " w=" + C.YLW + w + C.GRY + ")" + C.R;
    }

    static String pathStr(List<Integer> p, boolean colored) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < p.size(); i++) {
            if (colored) sb.append(C.MAG).append(C.BOLD);
            sb.append(p.get(i));
            if (colored) sb.append(C.R);
            if (i < p.size()-1) sb.append(colored ? C.GRY + "->" + C.R : "->");
        }
        return sb.toString();
    }

    static String stackStr(Deque<Integer> s) { return "top->" + Arrays.toString(s.toArray()); }

    static String pqStr(PriorityQueue<int[]> pq) {
        if (pq.isEmpty()) return "empty";
        StringBuilder sb = new StringBuilder("[");
        PriorityQueue<int[]> tmp = new PriorityQueue<>(pq);
        while (!tmp.isEmpty()) {
            int[] t = tmp.poll();
            sb.append("(d=").append(t[0]).append(",v").append(t[1]).append(")");
            if (!tmp.isEmpty()) sb.append(",");
        }
        return sb.append("]").toString();
    }

    static String edgeKey(int a, int b) { return Math.min(a,b) + "-" + Math.max(a,b); }

    static String hedgeStr(int w, boolean weighted, boolean isPath) {
        String col = isPath ? C.MAG + C.BOLD : C.GRY;
        if (!weighted) return col + "----------" + C.R;
        String ws = String.valueOf(w);
        int left = (10 - ws.length()) / 2;
        int right = 10 - ws.length() - left;
        return col + "-".repeat(left) + C.R
             + (isPath ? C.MAG + C.BOLD : C.DIM) + ws + C.R
             + col + "-".repeat(right) + C.R;
    }

    // --- rendering step (BFS/DFS/Dijkstra) ---

    static void step(Graph.State[] st, int[] dist, int ops, int sec,
                     String dsName, String dsCont, String desc,
                     boolean weighted, Set<String> pathE) {
        clear();
        String secLbl = weighted ? "Finalized" : "Visited";
        System.out.println("\n  " + C.BOLD + C.WHT + "Ops: " + C.R + C.YLW + ops + C.R
            + "   " + C.BOLD + C.WHT + secLbl + ": " + C.R + C.GRN + sec + C.R
            + "   " + C.BOLD + C.WHT + dsName + ": " + C.R + C.CYN + trunc(dsCont,45) + C.R);
        System.out.println("  " + C.GRY + rule(60) + C.R + "\n");
        Draw.topology(st, dist, weighted, pathE);
        System.out.println("\n  " + C.BOLD + C.WHT + "> " + C.R + desc);
        enter();
    }

    // --- legend ---

    static void legend() {
        System.out.println("  " + C.GRY + "Legend: " + C.R
            + C.GRY + "[n]" + C.R + "=unvisited  "
            + C.BLU + C.BOLD + "[n]" + C.R + "=queued  "
            + C.YLW + C.BOLD + "[n]" + C.R + "=processing  "
            + C.GRN + C.BOLD + "[n]" + C.R + "=visited  "
            + C.MAG + C.BOLD + "[n]" + C.R + "=path");
    }
}