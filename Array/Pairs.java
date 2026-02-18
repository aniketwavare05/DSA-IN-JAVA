  
public class Pairs {
    public static void getPair(int pair[]){
        int totalpair=0;
         for (int i = 0; i < pair.length; i++) {
             int curr = pair[i];
             for (int j = i+1; j < pair.length; j++) {
                 System.out.print("("+curr+"," + pair[j] + ")");
                  totalpair++;
                } 
             System.out.println();
         }
         System.out.println("total pairs = "+ totalpair);
        
    }
  public static void main(String[] args) {
    int pair[]={2,4,6,8,10};
    getPair(pair);
  }  
} 
