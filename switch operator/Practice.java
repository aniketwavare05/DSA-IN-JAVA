

// public class Practice {
//      public static  int meth(int a ,int b,int c){
//         return (a+b+c)/3;
//      }

//     public static void main(String[] args) {
//       // System.out.println(meth(3,4,5));
//       int add=meth(4, 7, 5);
//        System.out.println(add);
//     }
// }


// Write a method named isEven that accepts an int argument. The method should return true if the argument is even, or false otherwise. Also write a program to test your method.

// public class Practice{

//     public static boolean isEven(int n){
//     if(n % 2== 0){
//         return true;
//     }else{
//     return false;
//    }
   
// }
//     public static void main(String[] args) {
//        System.out.println(isEven(4)); 
//     }
//}



// 
// import java.util.Scanner;
// public class Practice{
//     // public static void isPali(int n){
//     //   int i=1;
//     //   while(i <= n){
//     //      int ld = n  % 10;
//     //      n = n /10;
//     //       System.out.print(ld);
//     //  } 
    // import java.util.Scanner;
    // public static boolean palindrom(int num){
    //     int i = num;
    //     int rev =0;
    //     while(i != 0){
    //         int ld = i % 10;
    //         rev = rev * 10 + ld;
    //         i = i / 10;
    //     }
    //     if(num == rev){
    //         return true;
    //     } 
    //     return false;
    //  }
    //  public static void main(String[] args) {
    
    //  Scanner sc =new Scanner(System.in);
    //  System.out.print("Enter the NUmber : ");
    //  int num = sc.nextInt();
    //  if(palindrom(num)){
    //     System.out.println("Number: "+ num +" is a palindrom");
    //  }else{
    //     System.out.println("Number: "+ num +" is not palindrom");  
    //  }
    // }
//}



// public class Practice {
//     public static int sumOfDigit(int num) {
//         int sum = 0;
//         while (num > 0) {
//             int ld = num % 10;  // get last digit
//             sum = sum + ld;     // add it to sum
//             num = num / 10;     // remove last digit
//         }
//         return sum;
//     }
//     public static void main(String[] args) {
//         System.out.println(sumOfDigit(123)); // Output: 6
//     }
// }


// public class Practice{
//     public static void main(String[] args) {
        // int row =5;
        // int col=5;
        // for(int line =1; line <= row; line++){
        //     for(int j =1; j <=col; j++){
        //         if(line == 1|| line == row || j == 1|| j == col){
        //             System.out.print("*");
        //         }else{
        //             System.out.print(" ");
        //         }
        //     }
        //     System.out.println();
        // }


        
        //  int n=5;
        //  for (int i = 1; i <=n; i++) {
        //      for(int j = 1; j <= n-i;j++){
        //         System.out.print("* ");
        //      }
        //      System.out.println( );
        //  }

         
         
        //  int n=5;
        //   for (int i = 1; i <=n; i++) {
        //      for(int j = 1; j <= n-i+1;j++){
        //         System.out.print(j+" ");
            
        //      }System.out.println( );
        //     }

        // int num=1;
        // int n=5;
        //   for (int i = 1; i <=n; i++) {
        //       for (int j = 1; j <=i; j++) {
        //          System.out.print(num+" "); 
        //          num++;
        //       }
        //       System.out.println();
        //   }  

        // int n = 5;
        // for (int i = 1; i <=n; i++) {
        //     for (int j = 1; j <= i; j++) {
            
        //         if((i+j) % 2 == 0){
        //             System.out.print(1);
        //         }else{
        //             System.out.print(0);
        //         }
        //     }
        //     System.out.println( );
        // }


        // int n=5;
        // // 1St half
        // for (int i = 1; i <= n; i++) {
        //     // star i
        //     for (int j = 1; j <= i; j++) {
        //        System.out.print("*");
        //     }
        //     // space 2*(n-1)
        //     for (int j = 1; j <=2*(n-i); j++) {
        //         System.out.print(" ");
        //     }
        //     // star i
        //     for (int j = 1; j <=i; j++) {
        //         System.out.print("*");
        //     }
        //     System.out.println( );
        // }


        // // 2nd half
        // for (int i = n; i >=1; i--) {
            
        //     //star
        //     for (int j = 1; j <=i; j++) {
        //         System.out.print("*");
        //     }
        //     // space 2*(n-i)
        //     for (int j = 1; j <=2*(n-i); j++) {
        //         System.out.print(" ");
        //     }
        //     // star
        //     for (int j = 1; j <=i; j++) {
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }
        

        
        // int n = 5;
        // for (int i = 1; i <=n; i++) {
        //     // space
        //     for (int j = 1; j <=n-i; j++) {
        //         System.out.print(" ");
        //     }
        //     // star
        //     for (int j =1 ; j <=n; j++) {
        //         System.out.print("*");
        //     }
        //     System.out.println( );
        // }



        // int n=5;
        // for (int i = n; i >=1; i--) {
        //     // space
        //     for (int j = 1; j <=n-i; j++) {
        //         System.out.print(" ");
        //     }
        //     // star
        //     for (int j =1 ; j <=n; j++) {
        //         System.out.print("*");
        //     }
        //     System.out.println( ); 
        // }


        // //
        // int n=5;
        // for (int i = 1; i <=n; i++) {
        //     //space
        //     for (int j = 1; j <=n-i; j++) {
        //         System.out.print(" ");
        //     }
        //     // hollow rectangle
        //     for (int j = 1; j <=n; j++) {
        //         if(i==1 || i==n || j==1 || j==n){
        //             System.out.print("*");
        //         }else{
        //             System.out.print(" ");
        //         }
            
        //     }
        //     System.out.println();
        // }


        //
    
        
 //}