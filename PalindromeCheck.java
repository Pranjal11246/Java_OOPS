import java.util.Scanner;

public class PalindromeCheck {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String check = "";
        for(int i=s.toCharArray().length-1;i>=0;i--){
            check+=s.charAt(i);
        }
        if(check.equals(s)){
            System.out.println("String is a Palindrome");
        }else{
            System.out.println("String is not a Palindrome");
        }
    }
}
