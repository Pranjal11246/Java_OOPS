import java.util.Scanner;

public class allsubsets {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int[] temp = new int[n];
        int i = 0,size = 0;
        pass(arr,i,n,temp,size);

    }
    private static void pass(int[] arr, int i, int n, int[] temp, int size){
        if(i==n){
            for(int j=0;j<size;j++){
                System.out.println("["+temp[j]+"]");
            }
            return;
        }
        temp[size]=arr[i];
        pass(arr,i+1,n,temp,size+1);
        pass(arr,i+1,n,temp,size);
    }
}
