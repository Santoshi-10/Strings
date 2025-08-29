import java.util.Scanner;
public class string {
    //string is immutable in java. to make strings mutable we hava stringbuilder.
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s="hello world";
        System.out.println(s);
        //Access through the method charAt
        System.out.println(s.charAt(0));
        //slicing
        String r="";
        for(int i=0;i<s.length()-1;i++)
        {
            r+=s.charAt(i);
        }
       System.out.println(r);
       System.out.println(s.toUpperCase());
       System.out.println(s.isEmpty());
       String[] str= s.split(" ");
       for(String i: str)
       {
        System.out.println(i);
       }
       System.out.println((int)'A');
       System.out.println((char)65);
       System.out.println(s.isBlank());
       System.out.println(s.toLowerCase());
       System.out.println(s.equals("hello World"));
       System.out.println(s.strip());
    //    String stri=sc.next();
    //    String strn=sc.nextLine();
    //    System.out.println(stri);
    //    System.out.println(strn);
       System.out.println(s.endsWith("d"));
       System.out.println(s.endsWith("ld"));
       System.out.println(s.startsWith("h"));
       System.out.println(s.codePointAt(0));
       char[] ch="hello".toCharArray();
       System.out.println(ch);
       System.out.println(s.indexOf("o"));
       System.out.println(s.lastIndexOf("o"));//it will return index of string that appears last. 
       System.out.println(s.lastIndexOf("o",3));//return the index within the given index.
       System.out.println(s.substring(2,7));
       String s1="hello";
       String s2="hello";
       System.out.println(s1.equals(s2));
    }
    
}
