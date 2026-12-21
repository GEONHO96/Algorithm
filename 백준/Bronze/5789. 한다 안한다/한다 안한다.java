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
        while (N-- > 0) {
            String S = br.readLine();
            int len = S.length();
            if (S.charAt(len / 2 - 1) == S.charAt(len / 2)) {
                bw.write("Do-it\n");
            } else {
                bw.write("Do-it-Not\n");
            }
        }
        bw.flush();
        bw.close();
        br.close();
    }
}