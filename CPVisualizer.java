import java.util.*;

public class CPVisualizer {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Util.clear();
        UI.banner();
        boolean go = true;
        while (go) {
            UI.menu();
            String ch = sc.nextLine().trim();
            Util.clear();
            switch (ch) {
                case "1": Algorithms.bfs();    break;
                case "2": Algorithms.dfs();    break;
                case "3": Algorithms.dijkstra(); break;
                case "4": Algorithms.binarySearch(); break;
                case "5": Algorithms.dsu();    break;
                case "0":
                    System.out.println(C.CYAN + C.BOLD + "\n  Bye!\n" + C.R);
                    go = false;
                    break;
                default:
                    System.out.println(C.RED + "  Invalid. Try again." + C.R);
            }
        }
    }
}