import java.util.*;
class Perfectnum{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int sum = 0;
        for(int i = 1 ; i<=a/2;i++){
            if(a%i==0){
                sum += i;
            }
        }
        if(sum==a){
            System.out.print("It's a perfect number");
        }
        else{
            System.out.print("It's not a perfect number");
        }
    }
}