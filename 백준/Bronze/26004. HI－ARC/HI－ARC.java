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
        int cntH = 0;
        int cntI = 0;
        int cntA = 0;
        int cntR = 0;
        int cntC = 0;
        int min = 0;
        for (int i = 0; i < N; i++) {
            if (S.charAt(i) == 'H') cntH++;
            if (S.charAt(i) == 'I') cntI++;
            if (S.charAt(i) == 'A') cntA++;
            if (S.charAt(i) == 'R') cntR++;
            if (S.charAt(i) == 'C') cntC++;
        }
        min = Math.min(cntH, Math.min(cntI, Math.min(cntA, Math.min(cntR, cntC))));
        bw.write(String.valueOf(min));
        bw.flush();
        bw.close();
    }
}