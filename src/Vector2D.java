import java.util.Objects;
public class Vector2D {
    private final int row;
    private final int col;
    public Vector2D(int row, int col){
        this.row = row;
        this.col = col;
    }
    public int getRow(){
        return row;
    }
    public int getCol(){
        return col;
    }
    public int manhattanDistance(Vector2D other){
        return Math.abs(row-other.row) + Math.abs(col-other.col);
    }
    public double euclideanDistance(Vector2D other){
        int dr = row - other.row;
        int dc = col - other.col;
        return Math.sqrt(dr * dr + dc * dc);
    }
    public String toString(){
        return "(" + row + ", "+col+")";
    }
    @Override public boolean equals(Object o){
        if(this ==o) return true;
        if(!(o instanceof Vector2D other)) return false;
        return row == other.row && col == other.col;
    }
    @Override public int hashCode(){
        return Objects.hash(row, col);
    }
}
