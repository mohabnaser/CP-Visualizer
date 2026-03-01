public class DSU {

    static int find(int[] par, int x) {
        return par[x] == x ? x : find(par, par[x]);
    }

    static int findNoC(int[] par, int x) {
        return par[x] == x ? x : findNoC(par, par[x]);
    }

    static int findCompress(int[] par, int x) {
        if (par[x] != x) {
            int root = findCompress(par, par[x]);
            System.out.println("  " + C.CYN + "Compress: parent[" + x + "] -> " + C.YLW + root + C.R);
            par[x] = root;
            return root;
        }
        return x;
    }

    static int countSets(int[] par) {
        int c = 0;
        for (int i = 0; i < par.length; i++) if (par[i] == i) c++;
        return c;
    }
}