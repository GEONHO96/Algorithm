import java.io.IOException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;

public class Main {
    public static class University implements Comparable<University> {
        String name;
        int amount;
        University(String name, int amount) {
            this.name = name;
            this.amount = amount;
        }
        @Override
        public int compareTo(University o) {
            return o.amount - this.amount;
        }
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int T = Integer.parseInt(br.readLine());
        while (T-- > 0) {
            int N = Integer.parseInt(br.readLine());
            University[] university = new University[N];
            for (int i = 0; i < N; i++) {
                String[] information = br.readLine().split(" ");
                String S = information[0];
                int L = Integer.parseInt(information[1]);
                university[i] = new University(S, L);
            }
            Arrays.sort(university);
            bw.write(university[0].name + "\n");
        }
        bw.flush();
        bw.close();
        br.close();
    }
}