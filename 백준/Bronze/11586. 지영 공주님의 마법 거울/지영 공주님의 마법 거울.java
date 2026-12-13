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
        String[] appearance = new String[N];
        for (int i = 0; i < N; i++) {
            appearance[i] = br.readLine();
        }
        int K = Integer.parseInt(br.readLine());
        if (K == 1) {
            for (int i = 0; i < N; i++) {
                bw.write(appearance[i] + "\n");
            }
        } else if (K == 2) {
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    bw.write(appearance[i].charAt(N - j - 1));
                }
                bw.write("\n");
            }
        } else if (K == 3) {
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    bw.write(appearance[N - i - 1].charAt(j));
                }
                bw.write("\n");
            }
        }
        bw.flush();
        bw.close();
        br.close();
    }
}