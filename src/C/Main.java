package C;

import java.util.*;

public class Main {

    static Set<Integer> members(int[] ids) {
        Set<Integer> set = new HashSet<>();

        for (int id : ids) {
            set.add(id);
        }

        return set;
    }

    static List<Integer> shared(Set<Integer> first,
                                Set<Integer> second) {
        List<Integer> answer = new ArrayList<>();

        for (int id : first) {
            if (second.contains(id)) {
                answer.add(id);
            }
        }

        Collections.sort(answer);
        return answer;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();
        int m = input.nextInt();

        int[] club1 = new int[n];
        int[] club2 = new int[m];

        for (int i = 0; i < n; i++) {
            club1[i] = input.nextInt();
        }

        for (int i = 0; i < m; i++) {
            club2[i] = input.nextInt();
        }

        Set<Integer> first = members(club1);
        Set<Integer> second = members(club2);

        List<Integer> result = shared(first, second);

        System.out.print(result.size());

        for (int id : result) {
            System.out.print(" " + id);
        }

        System.out.println();
        input.close();
    }
}