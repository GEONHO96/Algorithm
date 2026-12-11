import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int N = Integer.parseInt(br.readLine());
        String[] sentence = new String[N];
        for (int i = 0; i < N; i++) {
            sentence[i] = br.readLine();
        }
        for (int i = 0; i < N; i++) {
            bw.write((i + 1) + ". " + sentence[i] + "\n");
        }
        bw.flush();
        bw.close();
        br.close();
    }
}