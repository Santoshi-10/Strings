import java.util.Scanner;
public class evenLength {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String[] str=s.trim().split(" ");
        
        for(String i: str)
        {
            if(i.length()%2==0)
            {
                 System.out.println(i);
            }
        }
        
        
    }
    
}
