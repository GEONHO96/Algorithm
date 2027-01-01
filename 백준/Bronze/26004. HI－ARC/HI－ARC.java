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
        String S = br.readLine();
        int[] count = new int[26];
        for (int i = 0; i < N; i++) {
            count[S.charAt(i) - 'A']++;
        }
        int min = Integer.MAX_VALUE;
        for (char c : "HIARC".toCharArray()) {
            min = Math.min(min, count[c - 'A']);
        }
        bw.write(String.valueOf(min));
        bw.flush();
        bw.close();
        br.close();
    }
}