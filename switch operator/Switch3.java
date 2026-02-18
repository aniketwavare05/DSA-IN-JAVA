// import java.util.Scanner;
// public class Switch3 {
//     public static void main(String[] args) {
//         Scanner sc= new Scanner(System.in);
//         System.out.println("Enter a day number : ");
//         int day=sc.nextInt();
        
//         switch (day) {
//             case 1:
//              System.out.println("Monday");
//                 break;
//             case 2:
//              System.out.println("Tuesday");
//                 break;
//             case 3:
//              System.out.println("Wednesday");
//                 break;
//             case 4:
//              System.out.println("Thursday");
//                 break;
//             case 5:
//              System.out.println("Friday");
//                 break;
//             case 6:
//              System.out.println("Saturaday");
//                 break;
//             case 7:
//              System.out.println("Sunday");
//                 break;                
//             default:
//                 System.out.println("Invalid Day");
//         }
//     }
// }



// public class Switch3{
//   public static void main(String[] args) {
//     int[] nums={4,5,3,7,1,2}; 
//     int sumArr=sumArr(nums);
//     System.out.println(sumArr);
//   }
//   public static int sumArr(int[] nums){
//     int curSb=1;
//     int max=Integer.MIN_VALUE;
//     for (int val : nums) {
//         curSb = curSb * val;
//         max=Math.max(curSb, max);

//         if(curSb < 0){
//             curSb = 0;
//         }
//     }return max;
//   }

// }


public class Switch3{
  public static boolean isPrime(int n){
    if(n==2){
      return true;
    }
    for (int i = 2; i < n-1; i++) {
        if(n % i == 0){
          return false;
        }
    } 
    return true;
  }

  public static void range(int n){
    for (int i = 2; i <= n; i++) {
        if(isPrime(i)){
          System.out.print(i+" ");
        }
    }
    System.out.println( );
  }

  public static boolean EvenOdd(int n){
    
    for (int i = 1; i <=n; i++) {
        if(n % 2 == 0){
          return true;
        }
        
    }return false;
  }
  public static void Range(int n){
    for (int i = 1; i <=n; i++) {
        if(EvenOdd(i)){
           System.out.print(i+" ");
        }
    }System.out.println( );
  }
  public static void main(String[] args) {
   // System.out.println(isPrime(77));
  // range(47);
  
   System.out.println(EvenOdd(21)); 
    Range(20);
  }
}