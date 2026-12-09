import java.io.IOException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        String[] S = br.readLine().split("\\(\\^0\\^\\)", -1);
        int len1 = S[0].length();
        int len2 = S[1].length();
        int cnt1 = 0;
        int cnt2 = 0;
        for (int i = 0; i < len1; i++) {
            if (S[0].charAt(i) == '@') cnt1++;
        }
        for (int i = 0; i < len2; i++) {
            if (S[1].charAt(i) == '@') cnt2++;
        }
        bw.write(cnt1 + " " + cnt2);
        bw.flush();
        bw.close();
        br.close();
    }
}