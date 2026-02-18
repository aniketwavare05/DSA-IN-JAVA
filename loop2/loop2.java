
//       // for loop
//       Scanner sc= new Scanner(System.in);
//       System.out.println("Please Enter a num: ");
//       int n=sc.nextInt();

//     //   for (int i = 1; i <=  n; i++) {
//     //       //System.out.println(i);
//     //       System.out.println("hello World");
//     //   }
      
//       // while loop
//     //   int num=1;
//     //   while(num<=10)
//     //   {
//     //     System.out.println(num);
//     //     num++;
//     //   }

//     //do while

//     // int nm=1;
//     // do { 
//     //     System.out.println("Hello World");
//     //     nm++;
//     // } while (nm <= n);
//   }    
// }


// fibonacci number
import java.util.Scanner;
public class loop2{
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Please Enter a number: ");
    int nm=sc.nextInt();

    int a = 0;
    int b = 1;
    int count = 2;
    while (count <= nm) {
      int temp = b;
      b = b + a;
      a = temp;
      count++;  
    } 
    
    System.out.println(b);
  }
}



// no of occurances


// public class loop2{
//   public static void main(String[] args) {
    
//     int count=0;
//      int n=45535;
//     while(n>count){
//       int rem=n % 10;
//       if(rem == 5){
//         count++;
//       }
//       n = n / 10;
//     }
//     System.out.println(count);
//   }
// }



// public class loop2{
//   public static int maxSubArray(int[] nums) {
//         int cur =0, maxsum=Integer.MIN_VALUE;
//         for(int val :nums){
//             cur=cur + val;
//             maxsum =Math.max(cur,maxsum);
//             if(cur < 0){
//                 cur = 0;
//             }
//         }
//         return maxsum;
//     }
// public static void main(String[] args) {
//     int [] arr={2,-3,5,-7,8,9};

//     long maxSubArray=maxSubArray(arr);
//     System.out.println("maximum sub Array is: "+maxSubArray );

//     // reverse  the number...................

//     // int rev = 0;
//     // int num = 123456;
//     // while(num > 0){
//     //   int rem = num % 10;
//     //   num /= 10;
//     //   rev =rev * 10 + rem;
//     // }
//     // System.out.println(rev);
//   }
// }



// find the number of even digit
// public class loop2{
//   public static void main(String[] args) {
//      int[] nums={-12,345,-245,6,7896};
//      System.out.println(findNumbers(nums));
//   }
//   public static int findNumbers(int[] nums){
//      int count =0;
//      for(int num:nums){
//       if(even(num ))
//       count++; 
//      }return count;
//   }
//    static boolean even(int nums){
//     int nmOfdigits=digits(nums);
//     // if(nmOfdigits % 2==0){
//     //   return true;
//     // }
//      return  nmOfdigits % 2==0;
//   }
//   static int digits(int nums){
//     if(nums < 0){
//       nums= nums * -1;
//     }
//     // int count =0;
//     // while(nums > 0){
//     //   count++;
//     //   nums = nums / 10;
//     // } return count;
//     return (int)Math.log10(nums) + 1;
//   }
// }


// public class loop2{
//   public static void main(String[] args) {
// int [][] arr={ {1 ,2 , 3},{3 , 2, 1}}; 
// int maxVlaue=maximumWealth(arr); 
// System.out.println(maxVlaue);
//   }
//   public static int maximumWealth(int[][] accounts){
  
//   int max=Integer.MIN_VALUE;
//      for (int persons = 0; persons < accounts.length; persons++) {

//       int sum =0;
//       for(int account=0; account < accounts[persons].length;account++){
//          sum = sum + accounts[persons][account];
//      }
//      if(sum >max){
//       max=sum;
//      }
//     }return max;
// }
// }