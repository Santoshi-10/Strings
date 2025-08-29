import java.util.Arrays;
public class swapRec {
    public static void main(String[] args) {

        int[] arr={1,2,3,4,4,5,6,7};
        int i=0;
        while(i<=(arr.length/2))
        {
            int t=arr[i];
            arr[i]=arr[arr.length-i-1];
            arr[arr.length-i-1]=t;
            i++;
        }
        System.out.println(Arrays.toString(arr)); 
        
        
        // int[] arr={1,2,3,4,4,5,6,7};
        // int i=0;
        // int e=arr.length-1;
        // while(i<=(arr.length/2))
        // {
        //     int t=arr[i];
        //     arr[i]=arr[e];
        //     arr[e]=t;
        //     i++;
        //     e--;
        // }
        // System.out.println(Arrays.toString(arr)); 
        
        
    }
    
    
}
