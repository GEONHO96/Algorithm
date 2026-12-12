import java.io.IOException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int T = Integer.parseInt(br.readLine());
        int totalSum = (65 + 90) * 26 / 2;
        while (T-- > 0) {
            String S = br.readLine();
            int len = S.length();
            int sum = totalSum;
            boolean[] visited = new boolean[26];
            for (int i = 0; i < len; i++) {
                char ch = S.charAt(i);
                if (!visited[ch - 'A']) {
                    sum -= ch;
                    visited[ch - 'A'] = true;
                }
            }
            bw.write(sum + "\n");
        }
        bw.flush();
        bw.close();
        br.close();
    }
}