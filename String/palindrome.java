
// public class palindrome{

//     public static boolean isPali(String str){
//          for (int i = 0; i < str.length() /2; i++) {
//             int n=str.length();
//              if(str.charAt(i) != str.charAt(n-1-i)){
//                 return false;
//              }
//          }
//          return true;
//     }
//     public static void main(String[] args) {
//         String str ="nitin";
//         System.out.println(isPali(str));

//     }
// }


public class palindrome{
    public static boolean isPalindrome(String s){
        s= s.toLowerCase().replaceAll("[^a-z0-9]","");
        int i =0;
        int j=s.length()-1;
        while(i<=j){
            if(s.charAt(i) != s.charAt(j)){
               return false;
            }
            i++;
            j--;
        } 
        return true;
    }
    public static void main(String[] args) {
        String s = "A man, a plan, a canal: Panama";
        System.out.println(isPalindrome(s));
    }
}