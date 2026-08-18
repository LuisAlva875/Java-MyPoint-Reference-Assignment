package principal;

/**
 *
 * @author Luis Alva
 */
public class TestMyPoint {
    
    public static void main(String[ ] args){
        MyPoint start = new MyPoint(10,10);
        MyPoint end = new MyPoint(20,30);
        
        System.out.println ("El valor de start es: " +start.toString());
        System.out.println ("El valor de end es: " +end.toString());
        
        MyPoint stray=end;
        stray.x=30;
        stray.y=40;
               
        System.out.println ("\nEl valor de start es: " +start.toString());
        System.out.println("El valor de end es: " +end.toString());
        System.out.println("El valor de stray es: " +stray.toString());
    }
}
