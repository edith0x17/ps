import java.io.*;
import java.util.*;

public class Main {
    static int n;
    static int[] numbers;
    static char[] operators;
    static int answer = Integer.MIN_VALUE;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());
        numbers = new int[n / 2 + 1];
        operators = new char[n / 2];
        String s = br.readLine();
        int idx1 = 0, idx2 = 0;
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (i % 2 == 0) numbers[idx1++] = ch - '0'; // numbers
            else operators[idx2++] = ch; // operators
        }
        go(0, numbers[0]);
        System.out.println(answer);
    }

    static int oper(char op, int a, int b) {
        if (op == '+') return a + b;
        if (op == '-') return a - b;
        if (op == '*') return a * b;
        return 0;
    }

    static void go(int here, int sum) {
        // 기저 조건: 모든 숫자를 계산한 경우
        if (here == numbers.length - 1) {
            answer = Math.max(answer, sum);
            return;
        }

        // 1. 괄호를 추가하지 않는 경우
        go(here + 1, oper(operators[here], sum, numbers[here + 1]));

        // 2. 괄호를 추가하는 경우
        if (here + 2 <= numbers.length - 1) {
            int temp = oper(operators[here + 1], numbers[here + 1], numbers[here + 2]);
            go(here + 2, oper(operators[here], sum, temp));
        }

    }
}