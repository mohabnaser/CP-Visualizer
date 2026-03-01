public class UI {

    static void boxRow(String bc, String text, int w) {
        int pad = Math.max(0, w - 4 - text.length());
        System.out.println("  " + C.BOLD + bc + "|" + C.R
            + "  " + C.BOLD + C.WHT + text + C.R
            + " ".repeat(pad)
            + C.BOLD + bc + "  |" + C.R);
    }

    static void menuRow(String nc, String num, String lbl, int w) {
        int pad = Math.max(0, w - 7 - lbl.length());
        System.out.println("  " + C.BOLD + C.WHT + "|" + C.R
            + "  " + nc + C.BOLD + num + C.R
            + "  " + C.WHT + lbl + " ".repeat(pad)
            + C.BOLD + C.WHT + "  |" + C.R);
    }

    static void banner() {
        int w = 53;
        System.out.println("  " + C.BOLD + C.CYN + "+" + "=".repeat(w) + "+" + C.R);
        boxRow(C.CYN, ">> CP VISUALIZER  --  Console Edition", w);
        System.out.println("  " + C.BOLD + C.CYN + "|" + "-".repeat(w) + "|" + C.R);
        boxRow(C.CYN, "CS251 | Task 1 | Individual Assignment | Java", w);
        System.out.println("  " + C.BOLD + C.CYN + "+" + "=".repeat(w) + "+" + C.R);
        System.out.println(C.GRY + "  5 algorithms: BFS  DFS  Dijkstra  BinarySearch  DSU" + C.R);
        System.out.println(C.GRY + "  Each runs step-by-step. Follow the prompts." + C.R + "\n");
    }

    static void menu() {
        int w = 30;
        System.out.println("  " + C.BOLD + C.WHT + "+" + "=".repeat(w) + "+" + C.R);
        boxRow(C.WHT, "Select Algorithm", w);
        System.out.println("  " + C.BOLD + C.WHT + "|" + "-".repeat(w) + "|" + C.R);
        menuRow(C.GRN,  "1", "BFS (Breadth-First)",    w);
        menuRow(C.CYN,  "2", "DFS (Depth-First)",      w);
        menuRow(C.YLW,  "3", "Dijkstra Shortest Path", w);
        menuRow(C.MAG,  "4", "Binary Search",          w);
        menuRow(C.BLU,  "5", "DSU ",       w);
        menuRow(C.RED,  "0", "Exit",                   w);
        System.out.println("  " + C.BOLD + C.WHT + "+" + "=".repeat(w) + "+" + C.R);
        System.out.print(C.BOLD + "\n  Choice -> " + C.R);
    }

    static void header(String name, String col, String time, String space, String ds, String extra) {
        Util.clear();
        System.out.println();
        int w = 53;
        System.out.println("  " + C.BOLD + col + "+" + "=".repeat(w) + "+" + C.R);
        boxRow(col, name, w);
        System.out.println("  " + col + "|" + "-".repeat(w) + "|" + C.R);
        boxRow(col, "Time:  " + time, w);
        boxRow(col, "Space: " + space, w);
        boxRow(col, "DS:    " + ds, w);
        boxRow(col, "Info:  " + extra, w);
        System.out.println("  " + C.BOLD + col + "+" + "=".repeat(w) + "+" + C.R + "\n");
        Util.legend();
        System.out.println("\n" + C.GRY + "  Press ENTER at each step..." + C.R + "\n");
        Util.enter();
    }

    static void done(String col, String msg, String detail) {
        System.out.println();
        int w = 51;
        System.out.println("  " + C.BOLD + col + "+" + "=".repeat(w) + "+" + C.R);
        boxRow(col, "v  " + msg, w);
        String clean = detail.replaceAll("\033\\[[;\\d]*m", "");
        int pad = Math.max(0, w - 4 - clean.length());
        System.out.println("  " + col + "|" + C.R + "  " + detail
            + " ".repeat(pad) + col + "  |" + C.R);
        System.out.println("  " + C.BOLD + col + "+" + "=".repeat(w) + "+" + C.R + "\n");
        System.out.print(C.GRY + "  Press ENTER to return to menu..." + C.R);
        CPVisualizer.sc.nextLine();
        Util.clear();
    }
}