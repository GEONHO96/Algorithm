import java.io.IOException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int N = Integer.parseInt(br.readLine());
        if (N % 2 == 0) {
            bw.write("I LOVE CBNU");
        } else {
            for (int i = 0; i < N; i++) {
                bw.write("*");
            }
            bw.write("\n");
            for (int i = 0; i < N / 2 + 1; i++) {
                for (int j = 0; j < N / 2 - i; j++) {
                    bw.write(" ");
                }
                bw.write("*");
                if (i > 0) {
                    for (int j = 1; j < 2 * i; j++) {
                        bw.write(" ");
                    }
                    bw.write("*");
                }
                bw.write("\n");
            }
        }
        bw.flush();
        bw.close();
        br.close();
    }
}