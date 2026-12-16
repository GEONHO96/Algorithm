import java.io.IOException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        String x = br.readLine();
        boolean FA = false;
        while (true) {
            int len = x.length();
            int first = x.charAt(0) - '0';
            String y = String.valueOf(len * first);
            if (x.equals(y)) {
                FA = true;
                break;
            }
            x = y;
        }
        if (FA) {
            bw.write("FA");
        } else {
            bw.write("NFA");
        }
        bw.flush();
        bw.close();
        br.close();
    }
}