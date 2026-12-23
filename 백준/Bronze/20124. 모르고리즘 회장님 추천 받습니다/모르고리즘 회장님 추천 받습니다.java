import java.io.IOException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;

public class Main {
    public static class Candidate implements Comparable<Candidate> {
        String name;
        int votes;
        Candidate(String name, int votes) {
            this.name = name;
            this.votes = votes;
        }
        public int compareTo(Candidate c) {
            if (this.votes == c.votes) {
                return this.name.compareTo(c.name);
            }
            return Integer.compare(c.votes, this.votes);
        }
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int N = Integer.parseInt(br.readLine());
        Candidate[] candidate = new Candidate[N];
        for (int i = 0; i < N; i++) {
            String[] information = br.readLine().split(" ");
            String name = information[0];
            int votes = Integer.parseInt(information[1]);
            candidate[i] = new Candidate(name, votes);
        }
        Arrays.sort(candidate);
        bw.write(candidate[0].name);
        bw.flush();
        bw.close();
        br.close();
    }
}