public class Node implements Comparable<Node>{
    public final Vector2D pos;
    public final int fscore;
    public Node(Vector2D pos, int fscore){
        this.pos = pos;
        this.fscore = fscore;
    }
    @Override
    public int compareTo(Node other){
        return Integer.compare(this.fscore, other.fscore);
    }
}
