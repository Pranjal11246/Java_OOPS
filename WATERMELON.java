import java.util.Scanner;

public class WATERMELON {
    public static void main(String args[]){
        Scanner sc  = new Scanner(System.in);
        int watermelons = sc.nextInt();
        if(watermelons%2==0 && watermelons>2){
            System.out.println("YES");
        }else{
            System.out.println("NO");
        }
    }
}
