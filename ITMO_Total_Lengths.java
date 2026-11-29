import java.io.*;
import java.util.*;

public class Main {

    static FastScanner fs = new FastScanner(System.in);
    static PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

    static final int MOD = 1_000_000_007;
    static final int INF = (int) 1e9;

    public static void main(String[] args) throws Exception {
        //int t = fs.nextInt();
        int t = 1;
        
        while (t-- > 0) {
            solve();
        }
        
        out.flush();
    }
    
    static void solve() {
        int n;
        long s, result;
        n = fs.nextInt();
        s = fs.nextLong();
        result = 0l;
        long currSum = 0l;
        
        int[] nums = new int[n];
        
        for(int i = 0; i < n; i++) {
            nums[i] = fs.nextInt();
        }
        
        int l = 0, r = 0;
        
        for(; r < n; r++) {
            currSum += (long) nums[r];
            
            while(currSum > s && l <= r) {
                currSum -= (long) nums[l];
                l++;
            }
            
            long num = r - l + 1;
            
            result += (num * (num + 1l)) / 2l;
        }
        
        out.println(result);
    }

    // --------- Fast Scanner ----------
    static class FastScanner {
        private final BufferedReader br;
        private StringTokenizer st;

        FastScanner(InputStream is) {
            br = new BufferedReader(new InputStreamReader(is));
        }

        String next() {
            while (st == null || !st.hasMoreTokens()) {
                try {
                    String line = br.readLine();
                    if (line == null) return null;
                    st = new StringTokenizer(line);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            return st.nextToken();
        }

        int nextInt() {
            return Integer.parseInt(next());
        }

        long nextLong() {
            return Long.parseLong(next());
        }

        double nextDouble() {
            return Double.parseDouble(next());
        }

        String nextLine() {
            try {
                st = null;
                return br.readLine();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
