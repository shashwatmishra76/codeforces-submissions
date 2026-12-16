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
        long p;
        int songCount = Integer.MAX_VALUE;
        int start = 0;
        
        n = fs.nextInt();
        p = fs.nextLong();
        long[] positivity = new long[n];
        long sum_all = 0l;
        
        for(int i = 0; i < n; i++) {
            positivity[i] = fs.nextLong();
            sum_all += positivity[i];
        }
        
        long remainingP = p % sum_all;
        
        for(int i = 0; i < n; i++) {
            int j = i;
            int taken = 0;
            long currPos = 0l;
            
            while(currPos < remainingP) {
                currPos += positivity[j];
                taken++;
                j = (j + 1) % n;
            }
            
            // valid segment
            if(taken < songCount) {
                songCount = taken;
                start = i;
            }
        }
        
        out.println((start + 1) + " " + (songCount + ((p / sum_all) * n)));
    }
    
    static class MultiSet {
        private final TreeMap<Long, Integer> m = new TreeMap<>();
        void insert(long v) { m.merge(v, 1, Integer::sum); }
        void erase(long v) { int c = m.get(v); if (c == 1) m.remove(v); else m.put(v, c - 1); }
        long first() { return m.firstKey(); }
        long last() { return m.lastKey(); }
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
