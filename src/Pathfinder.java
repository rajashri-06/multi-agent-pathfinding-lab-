import java.util.*;
public interface Pathfinder {
    List<Vector2D> findPath(Grid grid, Vector2D start, Vector2D goal);
    int getNodesExpanded();
    String getName();
}
