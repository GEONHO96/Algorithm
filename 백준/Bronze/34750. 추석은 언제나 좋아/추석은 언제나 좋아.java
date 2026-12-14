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
        if (N >= 1000000) {
            bw.write(N - (N * 80) / 100 + " " + (N * 80) / 100);
        } else if (N >= 500000) {
            bw.write(N - (N * 85) / 100 + " " + (N * 85) / 100);
        } else if (N >= 100000) {
            bw.write(N - (N * 90) / 100 + " " + (N * 90) / 100);
        } else {
            bw.write(N - (N * 95) / 100 + " " + (N * 95) / 100);
        }
        bw.flush();
        bw.close();
        br.close();
    }
}