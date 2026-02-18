
// public class sumOfTwoN{
//    public static void main(String[] args) {
//       int nm=31;
//       int i=2;
//       while(i<nm){
//          if(nm % i == 0){
//             System.out.println("number is not prime");
//             break;
//          }
//          System.out.println("number is prime");
//          break;  
//       }
//       }
   
// }
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.print("Enter the Number of rows: ");
//         int rows=sc.nextInt();
//         System.out.print("Enter the Number of Columns: ");
//         int cols=sc.nextInt();

//         for(int i=0;i<rows;i++){
//             for(int j=0;j<cols;j++){
//                 System.out.print("* ");
//             }
//             System.out.println();
//         }
//     }
// }

public class sumOfTwoN{
    public static void main(String[] args) {
        //int n=542005;
        
        // while(n>0){
        //    int ld = n % 10;
          
        //    n = n / 10;
        //      System.out.print(ld);
        // }


        int n = 12343;
        int rev =0;
        while(n>0){
           int ld = n % 10;
           rev = (rev % 10) +ld;
           n = n / 10;
           System.out.print(ld);
        }

    //    int num = 112;
    //    int n = 2;
    //    while(n < Math.sqrt(num) ){
    //     if(num % n == 0){
    //         System.out.println("number is not prime");
    //         break;
    //     }else{
    //         System.out.println("number is prime");
    //         break;   
    //     }
        
    //    } 

    //
    // int num =54;
    // int sum = 0; 
    //     if(num % 2 == 0){
    //         System.out.println("number is even");
    //        sum += num;
    //        System.out.println(sum);
    //     }else {
    //         System.out.println("Number is odd ");
    //        sum += num;
    //        System.out.println(sum);
    //     }
        
    
    // int star = 5;
    // for (int i = 1; i <= star; i++) {
    //     for(int j = i;j<=star;j++){
    //         System.out.print("* ");
    //     }
    //     System.out.println( );
    // }


    // int num =5;
    // for (int i =1; i <= num; i++) {
    //     for (int line = 1; line <= i; line++) {
    //         System.out.print(line);
    //     }
    //     System.out.println( );
    // }

    //  int n = 7;
    //  char ch='A';
    //  for (int line = 1; line <=n; line++) {
    //      for (int i = line; i <= n; i++) {
    //          System.out.print(ch+" " );
    //          ch++;
    //      }
    //      System.out.println( );
    //  }

    //  int n  = 5;
    //  int fact = 1;
    //  for (int i = 1; i <= n; i++) {
    //      fact = fact * i;

    //  }         System.out.println(fact);
   
    
    
    }
}
