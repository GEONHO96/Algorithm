import java.io.IOException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;

public class Main {
    public static class Problem implements Comparable<Problem> {
        String title;
        int difficulty;
        Problem (String title, int difficulty) {
            this.title = title;
            this.difficulty = difficulty;
        }
        @Override
        public int compareTo(Problem p) {
            return this.difficulty - p.difficulty;
        }
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int N = Integer.parseInt(br.readLine());
        Problem[] problem = new Problem[N];
        for (int i = 0; i < N; i++) {
            String[] information = br.readLine().split(" ");
            String title = information[0];
            int difficulty = Integer.parseInt(information[1]);
            problem[i] = new Problem(title, difficulty);
        }
        Arrays.sort(problem);
        bw.write(problem[0].title);
        bw.flush();
        bw.close();
        br.close();
    }
}