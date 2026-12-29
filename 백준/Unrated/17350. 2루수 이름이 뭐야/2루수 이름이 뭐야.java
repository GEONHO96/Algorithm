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
        boolean satisfied = false;
        while (N-- > 0) {
            String player = br.readLine();
            if (player.equals("anj")) {
                satisfied = true;
                break;
            }
        }
        bw.write(satisfied ? "뭐야;" : "뭐야?");
        bw.flush();
        bw.close();
        br.close();
    }
}