import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine());
        for (int t = 0; t < T; t++) {
            int num = Integer.parseInt(br.readLine());

            int[] dp = new int[11];
            dp[1] = 1;
            dp[2] = 2;
            dp[3] = 4;

            for (int idx = 4; idx <= num; idx++) {
                dp[idx] = dp[idx - 1] + dp[idx - 2] + dp[idx - 3];
            }

            sb.append(dp[num]).append("\n");
        }

        System.out.print(sb);
    }
}
