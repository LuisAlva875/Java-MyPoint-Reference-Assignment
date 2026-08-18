package principal;

/**
 *
 * @author Luis Alva
 */
public class MyPoint {
    
    public int x;
    public int y;
    
    public int getX(){
        return x;
    }
    
    public int getY(){
        return y;
    }
    
    public String toString(){
        return "["+x+","+y+"]";
        
    }
    
    public MyPoint(int a, int b){
        x=a;
        y=b;
    }
    
}
