import java.util.Scanner;
public class GreatestOfThree {
public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the first number : ");
    int a = sc.nextInt();
    System.out.println("Enter the second number : ");
    int b = sc.nextInt();
    System.out.println("Enter the third number : ");
    int c = sc.nextInt();
    int max = greater(a,b)==a?greater(a,c):greater(b,c);
    System.out.println("Greatest of three numebers is : "+max);
}
private static int greater(int a,int b){
    if(a>=b)return a;
    return b;
}
}
