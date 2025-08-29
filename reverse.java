import java.util.*;
public class reverse {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String r="";
        String s=sc.nextLine();
        String[] ss=s.split(" ");
        for(String str:ss)
        {
            
            r=r+rev(str)+" ";
        }
        System.out.println(r);
        
    }
    static String rev(String s)
    {
        String string="";
        for(int i=s.length()-1;i>=0;i--)
        {
            string+=s.charAt(i);
        }
       return string;

    }
    
}
