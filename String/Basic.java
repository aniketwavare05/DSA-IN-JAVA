

public class Basic {

    public static void printLe(String str){
        for (int i = 0; i < str.length(); i++) {
           System.out.print(str.charAt(i) + " "); 
        }
        System.out.println();
    }
    public static void main(String[] args) {
       
        char arr[] ={'a','b','c','d'} ;
        String str = "abcd";
        String str2 = new String("xyz@123");

        // Scanner sc = new Scanner(System.in);
        // // String name = sc.next();
        // String name = sc.nextLine();
        // System.out.println(name);

        String fullName = "Aniket Bhau";
        //System.out.println(fullName.length());
       


             // *********  concatenation
        String fName = "Aniket";
        String lName = "Wavare";
        String fullName1 = fName +" "+lName;
       // System.out.println(fullName1);



             //************  charAt
        String character = "Name of the student";
       // System.out.println(character.charAt(5));
        
        
        //printLe(character);

             
        
        //**** containes() ****/
             
        String s = "harshita";
        //System.out.println(s.contains("harsh"));
        if(s.contains("arsh")){
        //    System.out.println("Hlw");
        }
       // System.out.println(s.startsWith("har")); // ******startsWith();



       
             //************* */
        String p = "Priya";
        p = 10 + p;
        // System.out.println(p) ;
        // System.out.println("Priya"+10+20);// String + integer => String ()=>Priya1020
        // System.out.println(10+"vikas"+20);  // Int + String + int => String =>10vikas20
        // System.out.println(10+20+"gopi"); // Integer + String => Int+String =>30gopi
        // System.out.println('A'+"badmas"); 
        // System.out.println('A'+2);  // char + int => int=>67
        // System.out.println(2+'A'); //67



        //*************** Integer.parseInt() */
        String A = "725378";
        int n =Integer.parseInt(A);
        System.out.println(n+1);
    }
  
}
