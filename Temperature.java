public class Temperature {
    private double value;
    public Temperature(double t){
        if (t<-273.15) {
            throw new IllegalArgumentException("La temperature ne doit pas etre inferieure a -273.15");
            
        }
        this.value=t;
    }
    public double getValue(){
        return this.value;
    }
    public void setValue(double v){
        this.value=v;
    }
    public String toString(){
        return "Temperature: " + value + " °C";
    }

    
}
    class  Main {
    public static void main(String[] arg){
        Temperature t1=new Temperature(14);
        System.out.println(t1);
        try{
            Temperature t2= new Temperature(-300);
            System.out.println(t2.getValue());

        } catch(IllegalArgumentException e){
            System.out.println("Erreur: " + e.getMessage());
        }
    }
}

