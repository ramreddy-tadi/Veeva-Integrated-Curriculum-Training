package partA_Java;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
class Participant {
    String username;
    int problemsolved;
    int penalty;
    int rating;
    public Participant(String username, int problemsolved, int penalty, int rating) {
        this.username = username;
        this.problemsolved = problemsolved;
        this.penalty = penalty;
        this.rating = rating;
    }
}
public class Participants {
    public static void main(String[] args) {
        List<Participant>p = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no of particicpants");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            String username = sc.next();
            int problemsolved = sc.nextInt();
            int penalty = sc.nextInt();
            int rating = sc.nextInt();
            p.add(new Participant(username, problemsolved, penalty, rating));
        }
        p.sort(Comparator.comparingInt((Participant pr) -> pr.problemsolved).reversed().thenComparingInt(pr -> pr.penalty).thenComparing(Comparator.comparingInt((Participant pr) -> pr.rating).reversed()).thenComparing(pr -> pr.username));
        for (Participant pt : p) {
            System.out.println(pt.username + " " + pt.problemsolved + " " + pt.penalty + " " + pt.rating);
        }
    }
}
