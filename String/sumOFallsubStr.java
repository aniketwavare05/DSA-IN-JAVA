// sum of all substring of a number
public class sumOFallsubStr {
    public static void main(String[] args) {
        String s = "6759";
        int sum = 0;
        for (int i = 0; i < s.length(); i++) { 
          for (int j = i+1; j <=s.length(); j++) {
              String sub = s.substring(i,j);

              int num = Integer.parseInt(sub);
              System.out.print(sub+" ");
              sum += num;
          }
          System.out.println();
        }
        System.out.println("Total sum : "+sum);
    }
}
