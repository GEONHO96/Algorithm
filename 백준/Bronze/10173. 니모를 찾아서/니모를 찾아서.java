import java.io.IOException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        while (true) {
            String S = br.readLine();
            int len = S.length();
            String newS = "";
            boolean satisfied = false;
            if (S.equals("EOI")) {
                break;
            }
            for (int i = 0; i < len; i++) {
                if (S.charAt(i) >= 'A' && S.charAt(i) <= 'Z') {
                    newS += Character.toLowerCase(S.charAt(i));
                } else {
                    newS += S.charAt(i);
                }
            }
            for (int i = 0; i <= len - 4; i++) {
                if (newS.substring(i, i + 4).equals("nemo")) {
                    satisfied = true;
                    break;
                }
            }
            bw.write(satisfied ? "Found\n" : "Missing\n");
        }
        bw.flush();
        bw.close();
        br.close();
    }
}