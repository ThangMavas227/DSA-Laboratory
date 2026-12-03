package D;

import java.util.*;

public class Main {
    static final class Presence {
        final Map<Integer, Integer> lastSeen = new HashMap<>();

        void ping(int time, int device) {
            lastSeen.put(device, time);
        }

        List<Integer> onlineAt(int t) {
            int cutoff = t - 10;
            List<Integer> online = new ArrayList<>();

            for (Map.Entry<Integer, Integer> e : lastSeen.entrySet()) {
                if (e.getValue() > cutoff) {
                    online.add(e.getKey());
                }
            }

            Collections.sort(online);
            return online;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Presence p = new Presence();

        for (int i = 0; i < n; i++) {
            int time = sc.nextInt();
            int device = sc.nextInt();
            p.ping(time, device);
        }

        int t = sc.nextInt();
        List<Integer> online = p.onlineAt(t);

        System.out.print(online.size());
        for (int id : online) {
            System.out.print(" " + id);
        }
        System.out.println();

        sc.close();
    }
}
