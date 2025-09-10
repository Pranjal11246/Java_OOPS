import java.util.Arrays;
import java.util.Scanner;
public class Maxminarray {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] array = new int[5];
        for(int i=0;i<array.length;i++){
            int a = sc.nextInt();
            array[i] = a;
        }
        Arrays.sort(array);
        System.out.println("Max of array : "+array[array.length-1]);
        System.out.println("Min of array : "+ array[0]);
    }
}
