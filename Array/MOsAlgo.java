
import java.util.ArrayList;


   class Query{
      int L;
      int R;
      Query(int L, int R){
         this.L=L;
         this.R=R;
      }
   }
    
   public class MOsAlgo {
      static void printQuerySum(int a[], ArrayList<Query>q,int m){
         int n = a.length;
         for (int i = 0; i <m; i++) {
            int L = q.get(i).L;
            int R= q.get(i).R; 
            
            int sum =0;
            for (int j = L; j <= R; j++){
                sum += a[j];
              }

            System.out.println(sum);
         }
      }
   
   public static void main(String[] args) {
      int a[] = {1, 1, 2, 1, 3, 4, 5, 2, 8};
     
      ArrayList<Query> q = new ArrayList<>();
      q.add(new Query(0,4));
      q.add(new Query(1,3));
      q.add(new Query(2,4 ));

      int m =q.size();
      printQuerySum(a,q,m);
   } 
}
