public class PrintIndexed {
   /**
     * Prints each character of a given string followed by the reverse of its index.
     * Example: printIndexed("hello") -> h4e3l2l1o0
     */
   public static void printIndexed(String s) {
      int n = s.length();
      String output = "";
      for (int i=0; i<n; i++) {
         output += s.charAt(i);
         output += String.valueOf(n-i-1);
      }
      System.out.println(output);
   }

   public static void main(String[] args) {
      printIndexed("hello");
      printIndexed("cat"); // should print c2a1t0
   }
}