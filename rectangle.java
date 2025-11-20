public class rectangle {
   private double width;
   private double height;
   public double getWidth(){
      return width;
   }

   public double getHeight(){
      return height;
   }

   public void setWidth(double width){
      if (width<=0) {
         throw new IllegalArgumentException(" La largeur doit etre positive ");
         
      }
      this.width= width;
   }

   public void setHeight(double height){
      if (height<=0) {
         throw new IllegalArgumentException(" La hauteur doit etre positive ");
         
      }
      this.height= height;
   }
   public String toString(){
      return "Width: " + width + ", Height: " + height;
   }
}
class Main {
   public static void main(String[] args) {
      rectangle rect= new rectangle();
      rect.setWidth(2.5);
      rect.setHeight(0.50);
   System.out.println("Width: " + rect.getWidth());
   System.out.println("Height: " + rect.getHeight());
 }
 }