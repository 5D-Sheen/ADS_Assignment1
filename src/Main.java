import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Task 1
       /* Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(sumOfSquare(n));*/

        // Task 2
        int[] arr = {8, 1, 1, 1, 1, 1, 1, 1, 9, 10};
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(sumOfFirstNumbers(n, arr));

        // Task 3
       /* Scanner sc = new Scanner(System.in);
        int b = sc.nextInt();
        int n = sc.nextInt();
        System.out.println(sumOfNPowerOfB(b, n));*/

        // Task 4
        /*int n = new Scanner(System.in).nextInt();
        seqOfNElem(n);*/
    }

    // first question
    public static int sumOfSquare (int n) {
        // base case
        if (n <= 1)
            return 1; // as 1 * 1 is just 1

        // square of n -> O(1), the addition operation: O(1)
        return sumOfSquare(n - 1) + n * n;
        // so Big-O => O(n) the function sumOfSquare runs n times
    }

    // second question: O(n) the method runs n times
    public static int sumOfFirstNumbers(int n, int[] arr) {
        // base case
        if (n <= 0)
            return 0; // as the function already calculating the first elem in the addition operation

        //  n in the calling -> how counts left, n in the arr -> the position (index) of the num
        return sumOfFirstNumbers(n - 1, arr) + arr[n - 1]; // arr[n-1] the last elem, then calling(n-1, arr) calls again starting from new n
    }

    //third question: O(n) as the method calls n times
    public static int sumOfNPowerOfB(int b, int n) {
        // base case
        if (n == 0)
            return 1; // as b^0 is 1

        double powNum = Math.pow(b, n); // using power function for simplicity
        return sumOfNPowerOfB(b, n - 1) + (int) powNum; // return the number and call the method again with new n
    }

    // forth question : O(n) as the method calls n times
    public static void seqOfNElem(int n) {
        int x = new Scanner(System.in).nextInt(); // take input
        if (n - 1 > 0) // base case: while n is bigger than 0 call the method again
            seqOfNElem(n - 1);

        System.out.println(x); // prints from the last call, up to the first call

    }
}
