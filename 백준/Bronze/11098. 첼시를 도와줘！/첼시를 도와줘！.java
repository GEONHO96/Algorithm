import java.io.IOException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Arrays;

public class Main {
    public static class Player implements Comparable<Player> {
        int price;
        String name;
        Player (int price, String name) {
            this.price = price;
            this.name = name;
        }
        @Override
        public int compareTo(Player o) {
            return Integer.compare(o.price, this.price);
        }
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int n = Integer.parseInt(br.readLine());
        while (n-- > 0) {
            int p = Integer.parseInt(br.readLine());
            Player[] player = new Player[p];
            for (int i = 0; i < p; i++) {
                String[] information = br.readLine().split(" ");
                int price = Integer.parseInt(information[0]);
                String name = information[1];
                player[i] = new Player(price, name);
            } 
            Arrays.sort(player);
            bw.write(player[0].name + "\n");
        }
        bw.flush();
        bw.close();
        br.close();
    }
}