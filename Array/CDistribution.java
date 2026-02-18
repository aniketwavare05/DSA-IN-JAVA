// Chocolate Distribution
import java.util.Arrays;
public class CDistribution {
    public static int findMinDiff(int n[], int m){
        int res =Integer.MAX_VALUE;
        Arrays.sort(n);
        for(int i =0;i<=n.length-m;i++){
            int minElement = n[i];
            int maxElement= n[i+ m -1];
           res = Math.min(res,maxElement - minElement);
        }
        return res;
    }
  public static void main(String[] args) {
      int[] n = {7, 3, 2, 4, 9, 12, 56};
        int m = 5;

        System.out.println(findMinDiff(n, m));
  }    
}
