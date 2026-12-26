import java.io.IOException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int N = Integer.parseInt(br.readLine());
        int[] A = new int[N];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            A[i] = Integer.parseInt(st.nextToken());
        }
        int[] B = new int[N];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            B[i] =  Integer.parseInt(st.nextToken());
        }
        int totalSum = 0;
        int nonMyViewSum = 0;
        for (int i = 0; i < N; i++) {
            totalSum += A[i];
            if (B[i] == 0) {
                nonMyViewSum += A[i];
            }
        }
        bw.write(totalSum + "\n" + nonMyViewSum);
        bw.flush();
        bw.close();
        br.close();
    }
}