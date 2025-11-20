public class Point {
    private int x;
    private int y;
    public Point(){
        this(0,0);
    }
    public Point(int a, int b){
        this.x=a;
        this.y=b;
    }
    
    public void translate(int dx, int dy){
        this.x +=dx;
        this.y +=dy;

    }
    public String toString(){
        return "x=" + x + ", y=" + y;
    }
}

 class Main {
    public static void main(String[] arg){

        Point p1=new Point();
        p1.translate(8, 3);
        System.out.println(p1);
    }

    
}
