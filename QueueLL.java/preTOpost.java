import java.util.Stack;
public class preTOpost {
     static int prec(char ch) {
        if (ch == '^')
            return 3;
        else if (ch == '/' || ch == '*')
            return 2;
        else if (ch == '+' || ch == '-')
            return 1;
        else
            return -1;
    }

    // Function to check if operator is right-associative
    static boolean isRightAssociative(char c) {
        return c == '^';
    }

    public static String infix(String str){
        Stack<Character> s = new Stack<>();
        StringBuilder res = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char  ch = str.charAt(i);

            //add operand
            if((ch >='A' && ch <='Z')||
            (ch >='a' && ch <='z') ||
           (ch >='0' && ch <='9')){
            res.append(ch);
           }else if (ch == '(') {
               s.push('(');
           }else if(ch == ')'){
              while(!s.isEmpty() && s.peek() != '('){
                res.append(s.pop());
              }
              s.pop();
           }
           else{
            while(!s.isEmpty() && s.peek() !='(' && (prec(s.peek()) > prec(ch) || (prec(s.peek()) == prec(ch) && !isRightAssociative(ch)))){
                res.append(s.pop());
            }
            s.push(ch);
           }
        }
        while(!s.isEmpty()){
            res.append(s.pop());
        }
        return res.toString();
    }

    // public static String infTOpref(String str){
    //     Stack<Character> st= new Stack<>();
    //     StringBuilder  res= new StringBuilder();

    //     return

    // }
    public static void main(String[] args) {
        // String str="a*(b+c)/d";
        // System.out.println(infix(str)+" ");
    }    
}