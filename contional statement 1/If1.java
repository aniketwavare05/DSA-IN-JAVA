// public class If1{
//     public static void main(String[] args) {
//         // if ..else  Statement

//         int salary=9000;
//         // if(salary>10000){
//         //     salary=salary +2000;
//         // }else{
//         //     salary = salary+1000;
//         // }


//         // multiple if-else
//         // if(salary>10000){
//         //     salary=salary +1000;
//         // }else if (salary > 20000){
//         //     salary += 2000;
//         // }else{
//         //     salary = salary+30000; 
//         // }
//         // System.out.println(salary);
//     }
// }


//******* Questions 
// import java.util.Scanner;
// public class If1{
//     public static void main(String[] args) {
//         Scanner input= new Scanner(System.in);
//         System.out.print("Please Enter a num: ");
//         int nm1= input.nextInt();
//         int nm2= input.nextInt();
//         int nm3= input.nextInt(); 
        
//         // int max =nm1;
//         // if(nm2 >max){
//         //     max=nm2;
//         // } if (nm3>max){
//         //     max=nm3;
//         // }

//         int max=Math.max(nm3,Math.max(nm1, nm2));
//         System.out.println(max +" is the largest number");

//     }
// }


//   import java.util.Scanner;
//   public class If1{
//     public static boolean palindrom(int num){
//         int i = num;
//         int rev =0;
//         while(i != 0){
//             int ld = i % 10;
//             rev = rev * 10 + ld;
//             i = i / 10;
//         }
//         if(num == rev){
//             return true;
//         } 
//         return false;
//      }
//      public static void main(String[] args) {
    
//      Scanner sc =new Scanner(System.in);
//      System.out.print("Enter the NUmber : ");
//      int num = sc.nextInt();
//      if(palindrom(num)){
//         System.out.println("Number: "+ num +" is a palindrom");
//      }else{
//         System.out.println("Number: "+ num +" is not palindrom");  
//      }
//     }
//   }    


public class If1{
    public static int reverse(int x) {
        int num =x;
        int rev =  0;
        
        while(x > 0){
        
            int ld = x % 10;
            rev = rev * 10 + (ld);
             x = x / 10;
    
       
    }
    return rev;
 
    }
    public static void main(String[] args) {
      System.out.println(reverse(-123));
    }
}
