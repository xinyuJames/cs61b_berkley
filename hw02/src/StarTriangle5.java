public class StarTriangle5 {
   /**
     * Prints a right-aligned triangle of stars ('*') with 5 lines.
     * The first row contains 1 star, the second 2 stars, and so on. 
     */
   public static void starTriangle5() {
      int layer = 5;
      
      for (int i=0; i<layer; i++) {
         String output = "";
         for (int j=0; j<=i; j++) {
            output += "*";
         }
         System.out.println(output);
         
      }
   }
   
   public static void main(String[] args) {
      starTriangle5();
   }
}