import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int n = Integer.parseInt(br.readLine());
        int[] height = new int[n];
        boolean satisfied = true;
        for (int i = 0; i < n; i++) {
            height[i] = Integer.parseInt(br.readLine());
        }
        for (int i = 0; i < n; i++) {
            if (height[i] < 48) {
                satisfied = false;
                break;
            }
        }
        bw.write(satisfied ? "True" : "False");
        bw.flush();
        bw.close();
        br.close();
    }
}