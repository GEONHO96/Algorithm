import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        if (N >= 1000000) {
            System.out.print(N - (N * 80) / 100 + " " + (N * 80) / 100);
        } else if (N >= 500000) {
            System.out.print(N - (N * 85) / 100 + " " + (N * 85) / 100);
        } else if (N >= 100000) {
            System.out.print(N - (N * 90) / 100 + " " + (N * 90) / 100);
        } else {
            System.out.print(N - (N * 95) / 100 + " " + (N * 95) / 100);
        }
    }
}