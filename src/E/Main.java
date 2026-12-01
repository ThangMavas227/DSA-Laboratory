package E;


import java.util.*;

public class Main {

    record Segment(int length, int start, int end) {}

    static Segment longest(int[] songs) {
        Map<Integer, Integer> last = new HashMap<>();

        int left = 0;
        Segment best = new Segment(0, 0, 0);

        for (int right = 0; right < songs.length; right++) {
            int song = songs[right];

            Integer previous = last.get(song);

            if (previous != null && previous >= left) {
                left = previous + 1;
            }

            last.put(song, right);

            int length = right - left + 1;

            if (length > best.length()) {
                best = new Segment(length, left + 1, right + 1);
            }
        }

        return best;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] songs = new int[n];

        for (int i = 0; i < n; i++) {
            songs[i] = sc.nextInt();
        }

        Segment result = longest(songs);

        System.out.println(
            result.length() + " " +
            result.start() + " " +
            result.end()
        );

        sc.close();
    }
}

