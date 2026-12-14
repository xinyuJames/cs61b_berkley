public class StarTriangleN {
   /**
     * Prints a right-aligned triangle of stars ('*') with N lines.
     * The first row contains 1 star, the second 2 stars, and so on. 
     */
   public static void starTriangle(int N) {
      
      for (int i=0; i<N; i++) {
         String output = "";
         for (int j=0; j<=i; j++) {
            output += "*";
         }
         System.out.println(output);
         
      }
   }
   
   public static void main(String[] args) {
      starTriangle(7);
   }
}