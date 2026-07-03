import java.util.Scanner;
public class PrimeNumber{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        boolean Prime = true;

        if(num <= 1){
            Prime = false;
        }

        for(int i = 2; i <= Math.sqrt(num); i++){
                if(num % i == 0){
                    Prime = false;
                    break;
                }
            }
            System.out.println(Prime ? num + " is a prime number." : num + " is not a prime number.");
    }
}
