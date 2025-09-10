import java.util.Scanner;
public class CharInGivenString {
    public static void main(String[] args){
        int count=0;
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        for(int i=0;i<s.toCharArray().length;i++){
            count++;
        }
        System.out.println("Total characters in the string : "+count);

    }
}
