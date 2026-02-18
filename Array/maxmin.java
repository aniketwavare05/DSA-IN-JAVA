


public class maxmin {

   public static int maxmin(int num[]){
      int max = Integer.MIN_VALUE;
      int min = Integer.MAX_VALUE;
      for (int i = 0; i < num.length; i++) {
          if(max < num[i]){
            max = num[i];
          }
          
          if(min > num[i]){
            min = num[i];
          }
          
      }
      System.out.println("Smallest value is : "+min);
      return max;
   }
   public static void main(String[] args) {
       int num[]={ 12,33,45,93,63,18,05};
       System.out.println("largest value is:"+maxmin(num));
   }   
}
