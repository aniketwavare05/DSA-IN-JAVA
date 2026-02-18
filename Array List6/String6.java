
// import java.util.Arrays;

 
// public class String6 {
//     public static void main(String[] args) {
//          String a ="Kunal";
//          String b="Kunal";

//         //  System.out.println(a == b); // two referance variable are pointing to the same object
//         //  String a1 =new String("Kunal");
//         //  String b1=new String("Kunal");
//         //  System.out.println(a1 == b1);// ==is a comparator
//         //  System.out.println(a1.equals(b1));// it is a method
//         //  System.out.println(a1.charAt(0));

//         // operators
//         System.out.println('a'+'b');
//         System.out.println("a"+"b");
//         System.out.println('a'+ 3);
//         System.out.println((char)('a'+ 3));
//         System.out.println("a"+ 3);// when an
        
//         // ASCII value
//         for (int i = 0; i < 26; i++) {
//             char ch=(char)('A'+i);
//             System.out.print(ch+ " ");
//         }

//         for (int i = 97; i <=127; i++) {
//             int ch=((char) i);
//             System.out.println(ch+ " ");
//         }

//         // methods
//         String name="Aniket Wavare";
//         System.out.println(Arrays.toString(name.toCharArray() ));
//         System.out.println(name);
//         }
// }


// find the perticular character present in the String 

// public class String6{
//     public static void main(String[] args) {
//         String name = "Aniket";
//         char target='k';
//         boolean  str1=search(name, target);
//          System.out.println(search(name, target));
//     }
//     public static boolean search(String str ,char target){
//         if(str.length()== 0){
//             return false;
//         }
//         for (int i = 0; i < str.length(); i++) {
//             if( target == str.charAt(i)){
//                 return true;
//             }
//         }
//         return false;
//     }
// }
 

// find the longest prefix in the string

// public class String6{
//     public static void main(String[] args) {
//         String[] str={"Flower","Flow","Fligth"};
//         String strs=prefix(str);
//         System.out.println(strs);
//     }
//     public static String prefix(String[] str){
//         if(str==null || str.length == 0){
//             return " ";
//         }
//         String prefix=str[0];

//         for (int i = 0; i < str.length; i++) {
//             while(!str[i].startsWith(prefix)){
//                 prefix =prefix.substring(0,prefix.length() -1);
//                 if(prefix.isEmpty()){
//                     return " ";
//                 }
//             }
            
//         }return prefix;
//     }
// }

  

// string is palindrome 
// import java.util.Scanner;
// public class String6{
//     public static boolean Palindrome(String str){
//       for (int i = 0; i < str.length()/2; i++) {
//         int n=str.length();
//           if(str.charAt(i) != str.charAt(n-1-i)){
//             return false;
//           }
//       }return true;
//     }

//     public static float Direction(String str){
//         int x=0;
//         int y=0; 
//         for (int i = 0; i < str.length(); i++) {
//              char dir = str.charAt(i);
//              if(dir == 'S'){
//                 y--;
//              }else if(dir == 'N'){
//                 y++;
//              }else if(dir == 'W'){
//                 x--;
//              }else{
//                 x++;
//              }
//          }
//          int X2=x * x;
//          int Y2= y * y;
//          return (float)Math.sqrt(X2 + Y2);
//     }  
//     public static void main(String[] args) {
//         //  String str  = "nitin";
//         // System.out.println( Palindrome(str));

//         Scanner sc=new Scanner(System.in);
//         System.out.print("Enter the String : ");
//         String str=sc.nextLine();
//          // System.out.println( Palindrome(str));
//         System.out.println(Direction(str));
//     }
// }


// substring
import java.util.Arrays;
public class String6{
   public static String toUpperCase(String str){
      StringBuilder sb =new StringBuilder();
       char ch = Character.toUpperCase(str.charAt(0));
       sb.append(ch);

       for(int i=1;i<str.length();i++){
         if(str.charAt(i) == ' ' && i<str.length()-1){
            sb.append(str.charAt(i));
            i++;
            sb.append(Character.toUpperCase(str.charAt(i)));
         }else{
            sb.append(str.charAt(i));
         }
       }
       return sb.toString();
   }

   // ***** String Compression
   public static String StrCompress(String str1){
      String newStr="";

      for (int i = 0; i < str1.length(); i++) {
          Integer count =1;
          while(i<str1.length()-1 && str1.charAt(i) == str1.charAt(i+1)){
             count++;
             i++;
          } 
          newStr = newStr + str1.charAt(i);
          if(count > 1){
            newStr += count.toString();
          }
      }
      return newStr;
   }
   public static boolean Anagrams(){
      String str1="Earth";
      String str2="heart";

      str1=str1.toLowerCase();
      str2=str2.toLowerCase();

      if(str1.length() != str2.length()){
      return  false;
      }

       char[] a =str1.toCharArray();
       char[] b =str2.toCharArray();
       
       Arrays.sort(a);
       Arrays.sort(b);

       return Arrays.equals(a,b);

   }
   

   public static void main(String[] args) {
    //  String str="HelloWorld";
      //System.out.println(str.substring(0, 5));

      //****  largest String
      // String []str1={"apple","mango","banana"};
      // String largest =str1[0];
      //      for (int i = 1; i < str1.length; i++) {
      //         if(largest.compareTo(str1[i] )< 0){
      //               largest = str1[i];
      //         }   
      //      }
      //      System.out.println(largest);


      //****  print a to z

      // for (int i = 0; i < 26; i++) { 
      //     char ch=(char)('a'+ i);
      //     System.out.print(ch);
      // } 
      

      //******** 
      // StringBuilder sc =new StringBuilder("");
      // for (char i = 'A'; i <= 'Z'; i++) {
      //     sc.append(i);
      // }
      // System.out.println(sc);
      // System.out.println(sc.length());

      // String str=" Hi I am Aniket";
      // System.out.println(str.toUpperCase());
    

      //**** */ uppercase letter for 
      String str="hi i am Aniket";
     // System.out.println(toUpperCase(str));

      //
      String str1="aaabbcccdd";
     // System.out.println(StrCompress(str1));

      String str2 = "ApanaCollege".replace("l","");
      //System.out.println(str2);

      //****  Anagrams
     System.out.println(Anagrams());
   }
}

