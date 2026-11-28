import java.util.*;
class Pattern7 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=n-i+1;j>0;j--){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}