import java.util.NoSuchElementException;

public class Number {
    private double number;

    public Number(double number) {
        this.number = number;
    }

    public boolean isZero() {
        if (number == 0) {
            System.out.println("Zero = " + true);
        } else {
            System.out.println("Zero = " + false);
        }
        return number == 0;
    }

    public boolean isPositive() {
        boolean result = number > 0;
        System.out.println("Positive ="+result);
        return result;
    }

    public boolean isNegative() {
        boolean result = number < 0;
        System.out.println("Negative ="+result);
        return result;
    }

    public boolean isOdd() {
        boolean result = number%2!=0;
        System.out.println("Odd ="+result);
        return result;
    }

    public boolean isEven() {
        boolean result = number%2==0;
        System.out.println("Odd ="+result);
        return result;
    }

    public boolean isPrime() {
        if (number % 1 != 0 || number < 2) {
            System.out.println("Prime = false");
            return false;
        }

        int n = (int) number;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                System.out.println("Prime = false");
                return false;
            }
        }

        System.out.println("Prime = true");
        return true;
    }

    public boolean isAmstrong(){
        int n = (int)number;
        String check = String.valueOf(n);
        int sum=0;
        for(int i=0;i<check.length();i++){
            sum+= (int) Math.pow(Integer.parseInt(String.valueOf(check.charAt(i))),check.length());
        }
        boolean result = sum==number;
        System.out.println("Amstrong ="+result);
        return result;
    }

    public static void main(String[] args) {
        Number number = new Number(153);

        number.isZero();
        number.isPositive();
        number.isNegative();
        number.isOdd();
        number.isEven();
        number.isPrime();
        number.isAmstrong();
    }

}
