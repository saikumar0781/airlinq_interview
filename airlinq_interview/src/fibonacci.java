import java.util.Scanner;

public class fibonacci {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        System.out.println("0");
        System.out.println("1");
        fibonacciRecursion(n-2,0,1);
    }
    public static void fibonacciRecursion(int n,int start,int end)
    {
        if(n==0) return;
        int new_ele = start+end;
        System.out.print(new_ele+" ");
         fibonacciRecursion(n-1,end,new_ele);
    }
}
