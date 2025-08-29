import java.util.Scanner;
import java.util.Stack;
public class StrRevStack {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.print("enter the string: ");
        String str=sc.nextLine();
        Stack<Character> s=new Stack<>();
        for(char c: str.toCharArray())
        {
            s.push(c);
        }
        String t="";
        while(!s.isEmpty())
        {
            t+=s.pop();
        }
        System.out.println("reversed string is "+t);
        
    }
    
}
