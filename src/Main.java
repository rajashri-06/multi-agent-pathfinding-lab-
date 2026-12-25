public class Main {
    public static void main(String[] args) {
        String[] layout = {"...#.", ".#...", ".#.#.", "...#.", ".#..."};
        Grid grid = new Grid(layout);
        grid.print();
        Vector2D start = new Vector2D(0, 0);
        Vector2D goal = new Vector2D(2, 4);
        System.out.println(start.manhattanDistance(goal));
        System.out.println(start.euclideanDistance(goal));
        System.out.println(grid.getNeighbours(start));
    }
}
