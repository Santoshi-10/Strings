import java.util.Scanner;
public class GCD {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        while(a>0 && b>0)
        {
            if(a>b)
            {
                a%=b;
            }
            else
            {
                b%=a;
            }
        }
        if(a==0)
        {
            System.out.println(b);
        }
        else
        {
            System.out.println(a);
        }
        System.out.println(isPrime(4));
        
    }
    static boolean isPrime(int n)
    {
        int c=0;
        for(int i=1;i*i<=n;i++)
        {
            if(n%i==0)
            {
                c++;
            
            if(n/i !=i)
            {
                c++;
            }
        }
        }
        if(c==2)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
    
}
