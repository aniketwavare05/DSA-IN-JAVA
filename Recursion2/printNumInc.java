

public class printNumInc {

    public static void printIncNum(int n){
        // base case
        if(n==1){
            System.out.println(n);
            return ;
        }
        // Inner call
        printIncNum(n-1);
        // kaam
        System.out.println(n);
      
    
    }
    public static void main(String[] args) {
        int n =10;
        printIncNum(n);
    }
}
