public class Cell {
    private final boolean wall;
    public Cell(boolean wall){
        this.wall = wall;
    }
    public boolean isWall(){
        return wall;
    }
    public char toChar(){
        if(wall) return '#';
        else{
            return '.';
        }
    }
}
