package org.example;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static class Task12Result {
        double f;
        double sn, se, se10;
        int n, ne, ne10;
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.ROOT);
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter x value (-1 < x < 1): ");
        double x = scanner.nextDouble();

        System.out.print("Enter number of iterations n: ");
        int n = scanner.nextInt();

        System.out.print("Enter threshold e: ");
        double e = scanner.nextDouble();

        Task12Result result = task12(x, n, e);

        System.out.println("Results:");
        System.out.printf("1) Sum of %d terms: %.10f%n", result.n, result.sn);
        System.out.printf("2) Sum of %d terms > e = %.10f: %.10f%n", result.ne, e, result.se);
        System.out.printf("3) Sum of %d terms > e/10 = %.10f: %.10f%n", result.ne10, e/10, result.se10);
        System.out.printf("4) Exact function value: %.10f%n", result.f);
        System.out.printf("Error: %.2e%n", Math.abs(result.sn - result.f));
    }

    public static double getCurr(double prev, double x, int i) {
        // Рекуррентная формула для ряда
        if (i == 1) {
            return 2 * x;  // первый член ряда
        }
        return prev * (x * x) * (2.0 * i - 3) / (2.0 * i - 1);
    }

    public static Task12Result task12(double x, int n, double e) {
        Task12Result r = new Task12Result();

        r.f = Math.log((1 + x) / (1 - x));

        double a = 0.0;
        r.sn = 0.0;
        r.se = 0.0;
        r.se10 = 0.0;
        r.n = 0;
        r.ne = 0;
        r.ne10 = 0;

        // Цикл
        for (int i = 1; i <= n || Math.abs(a) > e / 10; i++) {
            a = getCurr(i == 1 ? 0.0 : a, x, i);

            if (i == 1) {
                a = getCurr(0.0, x, i);
            }

            if (i <= n) {
                r.sn += a;
                r.n++;
            }
            if (Math.abs(a) > Math.abs(e)) {
                r.se += a;
                r.ne++;
            }
            if (Math.abs(a) > Math.abs(e / 10)) {
                r.se10 += a;
                r.ne10++;
            }
        }

        return r;
    }
}