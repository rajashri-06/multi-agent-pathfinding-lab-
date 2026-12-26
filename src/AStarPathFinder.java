import java.util.*;
public class AStarPathFinder implements Pathfinder{
    private int nodesExpanded;
    public int getNodesExpanded(){
        return nodesExpanded;
    }
    @Override
    public String getName(){
        return "A*";
    }
    public List<Vector2D> findPath(Grid grid, Vector2D start, Vector2D goal){
        nodesExpanded=0;
        PriorityQueue<Node> openset = new PriorityQueue<>();
        Set<Vector2D> closedSet = new HashSet<>();
        Map<Vector2D, Integer> gscore = new HashMap<>();
        Map<Vector2D, Vector2D> parent = new HashMap<>();
        gscore.put(start, 0);
        int h = start.manhattanDistance(goal);
        openset.add(new Node(start, h));
        while(!openset.isEmpty()){
            Node curr = openset.poll();
            if(closedSet.contains(curr.pos)) continue;
            closedSet.add(curr.pos);
            nodesExpanded++;
            if(curr.pos.equals(goal)) return reconstructPath(parent, start, goal);
            for(Vector2D next : grid.getNeighbours(curr.pos)){
                if(closedSet.contains(next)) continue;
                int tentativeG = gscore.get(curr.pos)+1;
                if(tentativeG <gscore.getOrDefault(next, Integer.MAX_VALUE)){
                    parent.put(next, curr.pos);
                    gscore.put(next, tentativeG);
                    int f = tentativeG+next.manhattanDistance(goal);
                    openset.add(new Node(next, f));
                }
            }
        }
        return new ArrayList<>();
    }
    private List<Vector2D> reconstructPath(Map<Vector2D, Vector2D> parent, Vector2D start, Vector2D goal){
        List<Vector2D> path = new ArrayList<>();
        Vector2D curr = goal;
        while(curr!=null){
            path.add(curr);
            curr=parent.get(curr);
        }
        Collections.reverse(path);
        return path;
    }
}
