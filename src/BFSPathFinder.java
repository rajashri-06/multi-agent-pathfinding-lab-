import java.util.*;

public class BFSPathFinder implements Pathfinder{
    private int nodesExpanded;
    public int getNodesExpanded(){
        return nodesExpanded;
    }
    public List<Vector2D> findPath(Grid grid, Vector2D start, Vector2D goal){
        nodesExpanded=0;
        Queue<Vector2D> q = new ArrayDeque<>();
        Set<Vector2D> visited = new HashSet<>();
        Map<Vector2D, Vector2D> parent = new HashMap<>();
        q.add(start);
        visited.add(start);
        while(!q.isEmpty()){
            Vector2D curr = q.poll();
            nodesExpanded++;
            if(curr.equals(goal)){
                return reconstructPath(parent, start, goal);
            }
            for(Vector2D next : grid.getNeighbours(curr)){
                if(!visited.contains(next)){
                    visited.add(next);
                    parent.put(next, curr);
                    q.add(next);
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
    public String getName(){
        return "BFS";
    }  
}
