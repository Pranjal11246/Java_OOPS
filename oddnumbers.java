public class oddnumbers {
    public static void main(String[] args){
        int sum=0,count=0;
        for(int i=1;i<100;i++){
            if(i%2!=0){
                sum+=i;
                count++;
            }
        }
        System.out.println("Total odd numbers between 1 to 100 : "+count);
        System.out.println("Total odd numbers between 1 to 100 : "+sum);
    }
}
