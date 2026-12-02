package A;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        int[] ids = new int[n];

        for(int i = 0; i < n; i++) {
            ids[i] = sc.nextInt();
        }

        int[] counts = countBuckets(ids);

        int a = chooseBucket(counts, A_BUCKETS);
        int b = chooseBucket(counts, B_BUCKETS);

        int first = Math.min(a, b);
        int second = Math.max(a, b);

        System.out.println(first + " " + counts[first]);
        System.out.println(second + " " + counts[second]);
        System.out.println("MOVED " + (counts[a] + counts[b]));
    }

    static final int[] A_BUCKETS = {0, 2, 4};
    static final int[] B_BUCKETS = {1, 3, 5};
    static int[] countBuckets(int[] ids) {
        int[] counts = new int[6];
        for(int id : ids) {
            counts[id % 6]++;
        }
        return counts;
    }
    static int chooseBucket(int[] counts, int[] owned) {
        int best = owned[0];

        for(int bucket : owned){
            if(counts[bucket] < counts[best]){
                best = bucket;
            }
        }
        return best;
    } 
}
