class SquareRoot {
    public static void main(String[] args) {
        int num = 9;
        int sqrt = -1;

        // Start at 1 to avoid dividing by 0, and stop once i*i exceeds num
        for (int i = 1; i * i <= num; i++) {
            if (i * i == num) {
                sqrt = i;
                break; // Stop searching once found
            }
        }

        if (sqrt != -1) {
            System.out.println("Square root: " + sqrt); // Output: 3
        } else {
            System.out.println(num + " is not a perfect square.");
        }
    }
}
