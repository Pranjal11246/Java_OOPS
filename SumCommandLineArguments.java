import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SumCommandLineArguments {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        List<Integer> list = new ArrayList<>();
        int a=0;
        int sum=0;
        System.out.println("Enter -1 to stop ");
        while(a!=-1){
            sum+=a;
            a= sc.nextInt();
        }
        System.out.println("Sum of command line arguments : "+sum);

    }
}
