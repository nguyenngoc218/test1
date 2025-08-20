import java.util.Scanner;
public class kiemtra {
    public static Boolean ktr(long n) {
        if (n<2) {
            return false;
        }
        if (n==2) {
            return true;
        }
        if (n%2==0) {
            return false;
        }
        for (long i=3; i*i <= n;i+=2) {
            if (n%i==0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int soLanKtra = scanner.nextInt();
        for (int i=0;i<soLanKtra;i++) {
            long n = scanner.nextLong();
            if (ktr(n)){
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
        scanner.close();

    } 
}