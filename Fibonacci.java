public class Fibonacci {
    public static void main(String[] args) {
        int count = 20;
        long first = 0;
        long second = 1;

        for (int i = 1; i <= count; i++) {
            System.out.print(first);
            if (i < count) {
                System.out.print(" ");
            }

            long next = first + second;
            first = second;
            second = next;
        }
        System.out.println();
    }
}