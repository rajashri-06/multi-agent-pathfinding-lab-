import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
public class Grid {
    private final int rows;
    private final int cols;
    private final Cell[][] cells;
    public Grid(String[] layout){
        rows = layout.length;
        cols = layout[0].length();
        cells = new Cell[rows][cols];
        for(int r = 0; r<rows; r++){
            for(int c=0; c<cols; c++){
                cells[r][c] = new Cell(layout[r].charAt(c)=='#');
            }
        }
    }
    public boolean isInBound(int r, int c){
        return r>=0 && r<rows && c>=0 && c<cols;
    }
    public boolean isWalkable(int r, int c){
        return isInBound(r, c) && !cells[r][c].isWall();
    }
    public List<Vector2D> getNeighbours(Vector2D pos){
        List<Vector2D> neighbours = new ArrayList<>();
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        for(int i=0; i<4; i++){
            int nr = pos.getRow() +dr[i];
            int nc = pos.getCol() +dc[i];
            if(isWalkable(nr, nc)){
                neighbours.add(new Vector2D(nr, nc));
            }
        }
        return neighbours;
    }
    public void print(){
        for(int r=0; r<rows; r++){
            for(int c=0; c<cols; c++){
                System.out.print(cells[r][c].toChar()+" ");
            }
            System.out.println();
        }
    }
    public void printWithPath(List<Vector2D> path, Vector2D start, Vector2D goal){
        Set<Vector2D> pathSet = new HashSet<>(path);
        for(int r=0; r<rows; r++){
            for(int c=0; c<cols; c++){
                Vector2D pos = new Vector2D(r, c);
                if(pos.equals(start)) System.out.print("S ");
                else if(pos.equals(goal)) System.out.print("G ");
                else if(pathSet.contains(pos)) System.out.print("* ");
                else{
                    System.out.print(cells[r][c].toChar()+" ");
                }
            }
            System.out.println();
        }
    }
}
