import java.util.Scanner;
public class Replace {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String stobeInserted="hello";
        int index=sc.nextInt();
        String s1=s.substring(0,index+1)+stobeInserted+s.substring(index+1);
        System.out.println(s1);
        
    }
    static String m1(String s)
    {
        s="geeksGeeks";
        String r="";
        for(int i=0;i<s.length();i++)
        {
            r=r+s.charAt(i);
            if(i==4)
            {
               r=r+"for"; 
            }
        }
         return r;
    
    }
}
