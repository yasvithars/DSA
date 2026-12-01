import java.util.*;
class seriessum {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int sum = 0;
        int seriessum = 0;

        for(int i =1;i<=n;i++){
            sum += i;
            seriessum += sum;
        }
        System.out.println(seriessum);
    }
}