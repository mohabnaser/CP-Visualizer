import java.util.*;

public class Draw {

    static void topology(Graph.State[] st, int[] dist, boolean weighted, Set<String> pe) {
        int[][] adj = weighted ? Graph.W : Graph.ADJ;
        System.out.println("  " + C.GRY + "  Graph  (8 nodes, "
            + (weighted ? "weighted" : "unweighted") + ", undirected)" + C.R + "\n");

        System.out.print("  ");
        System.out.print(Util.node(0, st));
        System.out.print(Util.hedgeStr(adj[0][1], weighted, pe.contains(Util.edgeKey(0,1))));
        System.out.print(Util.node(1, st));
        System.out.print(Util.hedgeStr(adj[1][2], weighted, pe.contains(Util.edgeKey(1,2))));
        System.out.print(Util.node(2, st));
        System.out.print(Util.hedgeStr(adj[2][3], weighted, pe.contains(Util.edgeKey(2,3))));
        System.out.println(Util.node(3, st));

        String c07 = pe.contains(Util.edgeKey(0,7)) ? C.MAG + C.BOLD : C.GRY;
        String c16 = pe.contains(Util.edgeKey(1,6)) ? C.MAG + C.BOLD : C.GRY;
        String c25 = pe.contains(Util.edgeKey(2,5)) ? C.MAG + C.BOLD : C.GRY;
        String c34 = (pe.contains(Util.edgeKey(3,4)) || pe.contains(Util.edgeKey(3,5))) ? C.MAG + C.BOLD : C.GRY;

        if (weighted) {
            System.out.println("  "+c07+"   |"+C.R+"           "+c16+"|"+C.R+"           "+c25+"|"+C.R+"           "+c34+"|"+C.R);
            System.out.println("  "+c07+"   8"+C.R+"          "+c16+"11"+C.R+"           "+c25+"4"+C.R+"           "+c34+"14"+C.R);
            System.out.println("  "+c07+"   |"+C.R+"           "+c16+"|"+C.R+"           "+c25+"|"+C.R+"           "+c34+"|"+C.R);
        } else {
            System.out.println("  "+c07+"   |"+C.R+"           "+c16+"|"+C.R+"           "+c25+"|"+C.R+"           "+c34+"|"+C.R);
            System.out.println("  "+c07+"   |"+C.R+"           "+c16+"|"+C.R+"           "+c25+"|"+C.R+"           "+c34+"|"+C.R);
        }

        System.out.print("  ");
        System.out.print(Util.node(7, st));
        System.out.print(Util.hedgeStr(adj[7][6], weighted, pe.contains(Util.edgeKey(7,6))));
        System.out.print(Util.node(6, st));
        System.out.print(Util.hedgeStr(adj[6][5], weighted, pe.contains(Util.edgeKey(6,5))));
        System.out.print(Util.node(5, st));
        System.out.print(Util.hedgeStr(adj[5][4], weighted, pe.contains(Util.edgeKey(5,4))));
        System.out.println(Util.node(4, st));

        if (dist != null) {
            System.out.print("\n  " + C.BOLD + C.WHT + "Distances: " + C.R);
            for (int i = 0; i < Graph.N; i++) {
                String val = dist[i] >= Integer.MAX_VALUE / 2 ? "inf" : String.valueOf(dist[i]);
                String col = switch (st[i]) {
                    case PATH    -> C.MAG;
                    case VISITED -> C.GRN;
                    case CURRENT, QUEUED -> C.YLW;
                    default      -> C.GRY;
                };
                System.out.print(col + "[" + i + "=" + val + "]" + C.R + " ");
            }
            System.out.println();
        }
        System.out.println();
        Util.legend();
    }

    // --- DSU topology ---

    static void dsuTopology(int[] par, int[] rnk, Set<Integer> hl) {
        Map<Integer, String> rc = new LinkedHashMap<>();
        int ci = 0;
        for (int i = 0; i < Graph.N; i++) {
            int r = DSU.findNoC(par, i);
            if (!rc.containsKey(r)) rc.put(r, C.SET_COLS[ci++ % C.SET_COLS.length]);
        }

        System.out.println("  " + C.GRY + "  Graph  (8 nodes, colored by set)" + C.R + "\n");

        System.out.print("  ");
        dsuNode(0, par, rc, hl); System.out.print(C.GRY + "----------" + C.R);
        dsuNode(1, par, rc, hl); System.out.print(C.GRY + "----------" + C.R);
        dsuNode(2, par, rc, hl); System.out.print(C.GRY + "----------" + C.R);
        dsuNode(3, par, rc, hl);
        System.out.println();

        System.out.println("  " + C.GRY + "    |            |            |            |" + C.R);
        System.out.println("  " + C.GRY + "    |            |            |            |" + C.R);

        System.out.print("  ");
        dsuNode(7, par, rc, hl); System.out.print(C.GRY + "----------" + C.R);
        dsuNode(6, par, rc, hl); System.out.print(C.GRY + "----------" + C.R);
        dsuNode(5, par, rc, hl); System.out.print(C.GRY + "----------" + C.R);
        dsuNode(4, par, rc, hl);
        System.out.println();
        System.out.println();

        System.out.print("  " + C.BOLD + C.WHT + "Sets: " + C.R);
        for (Map.Entry<Integer,String> e : rc.entrySet()) {
            int root = e.getKey();
            String col = e.getValue();
            List<Integer> mem = new ArrayList<>();
            for (int i = 0; i < Graph.N; i++)
                if (DSU.findNoC(par, i) == root) mem.add(i);
            System.out.print(col + C.BOLD + "{"
                + mem.toString().replaceAll("[\\[\\] ]","") + "}" + C.R + "  ");
        }
        System.out.println();
        System.out.println("  " + C.GRY + "  (* = root)" + C.R);
    }

    static void dsuNode(int n, int[] par, Map<Integer,String> rc, Set<Integer> hl) {
        int root = DSU.findNoC(par, n);
        String col = hl.contains(n) ? C.YLW : rc.get(root);
        boolean isRoot = (par[n] == n);
        System.out.print(col + C.BOLD + (isRoot ? "[" + n + "*]" : "[" + n + " ]") + C.R);
    }

    static void dsuArrays(int[] par, int[] rnk, Set<Integer> hl) {
        System.out.print("  " + C.BOLD + C.WHT + "parent[]: " + C.R);
        for (int i = 0; i < par.length; i++) {
            boolean isRoot = (par[i] == i);
            String col = hl.contains(i) ? C.YLW : isRoot ? C.GRN : C.BLU;
            System.out.print(col + C.BOLD + "[" + i + "->" + par[i] + "]" + C.R + " ");
        }
        System.out.println();
        System.out.print("  " + C.BOLD + C.WHT + "rank[]:   " + C.R);
        for (int i = 0; i < rnk.length; i++) {
            String col = rnk[i] > 0 ? C.MAG : C.GRY;
            System.out.print(col + "[" + i + "=" + rnk[i] + "]" + C.R + " ");
        }
        System.out.println();
        System.out.print("  " + C.BOLD + C.WHT + "Roots:    " + C.R);
        for (int i = 0; i < par.length; i++)
            if (par[i] == i) System.out.print(C.GRN + C.BOLD + i + " " + C.R);
        System.out.println(C.GRY + "  (" + DSU.countSets(par) + " sets)" + C.R);
    }

    // --- binary search array ---

    static void bsArray(int[] arr, int lo, int mid, int hi, int rlo, int rhi) {
        System.out.print("  " + C.GRY);
        for (int i = 0; i < arr.length; i++) System.out.printf(" [%2d]", i);
        System.out.println(C.R);
        System.out.print("  ");
        for (int i = 0; i < arr.length; i++) {
            boolean inR = (lo < 0) || (i >= rlo && i <= rhi);
            String fmt;
            if      (lo >= 0 && i == mid)             fmt = C.BG_YLW + C.BLK + C.BOLD;
            else if (lo >= 0 && i == lo && lo != mid) fmt = C.BG_GRN + C.BLK + C.BOLD;
            else if (lo >= 0 && i == hi && hi != mid) fmt = C.BG_BLU + C.BLK + C.BOLD;
            else if (!inR)                            fmt = C.GRY + C.DIM;
            else                                      fmt = C.WHT;
            System.out.print(fmt + String.format("  %3d", arr[i]) + C.R);
        }
        System.out.println();
        if (lo >= 0) {
            System.out.print("  ");
            for (int i = 0; i < arr.length; i++) {
                if      (i == lo && i == mid && i == hi) System.out.print(C.BOLD+C.YLW+"  lmh"+C.R);
                else if (i == mid)                       System.out.print(C.BOLD+C.YLW+"  mid"+C.R);
                else if (i == lo)                        System.out.print(C.BOLD+C.GRN+"   lo"+C.R);
                else if (i == hi)                        System.out.print(C.BOLD+C.BLU+"   hi"+C.R);
                else                                     System.out.print("     ");
            }
            System.out.println();
        }
    }
}