import java.util.HashMap;
import java.util.HashSet;
public class str {
    public static void main(String[] args) {
        String s="hello";
        System.out.println(s.substring(2,4));
        System.out.println(s.substring(4));
        System.out.println(s.substring(0,5));
        System.out.println(s.substring(s.length()-3));
        System.out.println(s);
        HashSet<String> h=new HashSet<>();
        for(int i=0;i<s.length();i++)
        {
            for(int j=i+1;j<s.length();j++)
            {
                h.add(s.substring(i,j));
            }
        }
        System.out.println(h);
        for(String i:h)
        {
            if(i.length()%2==0)
            {
                System.out.println(i);
            }
        }
        System.out.println(h.size());
        System.out.println(s);
        System.out.println("str");
        System.out.println(s.valueOf('j'));
        // System.out.println(s.isUpperCase('c'));
        System.out.println("lezmni".substring(0));
        System.out.println("hello".indexOf('l'));
        System.out.println("hello".count('o'));
       System.out.println(Character.isDigit('0'));

    }
    
}
