import java.util.*;
public class Main {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        StringBuilder sb=new StringBuilder();
        int[] arr={3,30,34,5,9};
        int n=arr.length;
        for(int i=n-1;i>=0;i--){

            String s=String.valueOf(arr[i]);
            sb.append(s);

        }
        System.out.println(sb.toString());
    }
}
