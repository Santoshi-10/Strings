import java.util.Scanner;
import java.util.HashSet;
import java.util.Arrays;
import java.util.ArrayList;
public class array {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] a={1,2,3,4,5,6,89};
        HashSet<Integer> h=new HashSet<>();
        h.add(9);
        h.add(8);
        System.out.println(a.length);
        System.out.println(h.size());
        System.out.println(h);
        System.out.println(a[1]);
        System.out.println(Arrays.toString(a));
        Arrays.sort(a);
        System.out.println(Arrays.toString(a));
        ArrayList<Integer> arr=new ArrayList<>();
        arr.add(5);
        arr.add(8);
        arr.add(0,5);
        System.out.println(arr);
        System.out.println(arr.size());
        arr.remove(0);
        System.out.println(arr.get(1));
        System.out.println(arr);
        System.out.println(arr.indexOf(7));
        System.out.println(arr.isEmpty());
        //reverse of an array
        ArrayList<Integer> arrr=new ArrayList<>();
        for(int i: a)
        {
            arrr.add(i);
        }
        int s=0;
        int e=a.length-1;
        while(s<=e)
        {
           int t=arrr.get(s);
           arrr.set(s,arrr.get(e));
           arrr.set(e,t);
           s++;
           e--;
        }
        System.out.println(arrr);
    }
    
}
