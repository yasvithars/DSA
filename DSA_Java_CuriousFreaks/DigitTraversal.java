import java.util.*;
class DigitTraversal {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        int n=num;
        int ec=0;
        int oc=0;
        int count = 0;
        while(n>0){
            int d = n%10;
            count++;
            if(n%2==0){
                ec++;
            }
            else{
                oc++;
            }
            n=n/10;
        }
        System.out.print("The number is "+num);
        System.out.println("Digit count "+count);
        System.out.println("Even digit count "+ec);
        System.out.println("Odd digit count "+oc);
    }
}