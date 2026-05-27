package NewProblem;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Scanner;

public class EITASKDIS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();
        int n = sc.nextInt();
        int m = sc.nextInt();

        Integer[] jobs = new Integer[m];
        for (int i = 0; i < m; i++) {
            jobs[i] = sc.nextInt();
        }
        Arrays.sort(jobs);

        PriorityQueue<Person> workers = new PriorityQueue<>((a, b) -> {
            int compare = Long.compare(a.time, b.time);
            if (compare == 0) {
                compare = a.id - b.id;
            }
            return compare;
        });

        for (int i = 0; i < n; i++) {
            workers.add(new Person(i));
        }

        Arrays.sort(jobs, Comparator.reverseOrder());
        
        for (int i = 0; i < m; i++) {
            Person minWorker = workers.poll();
            minWorker.time += jobs[i];
            workers.offer(minWorker);
        }
        Person[] result = new Person[n];
        for (int i = 0; i < n; i++) {
            Person worker = workers.poll();
            result[worker.id] = worker;
        }
        for (int i = 0; i < result.length; i++) {
            sb.append(result[i].time).append(" ");
        }
        System.out.println(sb);
    }

    static class Person {
        int id;
        long time = 0;

        public Person(int id) {
            this.id = id;

        }
    }
}