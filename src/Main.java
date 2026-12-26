import java.util.*;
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
        
        Pathfinder[] algos = {new BFSPathFinder(), new AStarPathFinder()};
        for(Pathfinder algo : algos){
            List<Vector2D> path = algo.findPath(grid, start, goal);
            System.out.println("Algorithm: "+algo.getName());
            grid.printWithPath(path, start, goal);
            System.out.println("Path: "+path);
            System.out.println("Path length(steps): "+(path.isEmpty() ? 0:path.size()-1));
            System.out.println("Nodes expanded: "+algo.getNodesExpanded());
            System.out.println();
        }

    }
}
