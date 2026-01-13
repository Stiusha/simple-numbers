public class Main {
    public static void main(String[] args) {
        int[] arrayNumbers = new int[]{9, 3, 15, 4, 5, 6, 7, 8, 9, 10, 11, 13};
        printSimple(arrayNumbers);
    }

    public static boolean isSimple(int number) {
        if (number <= 1 || (number != 2 && number % 2 == 0)) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    static void printSimple(int[] numberArray) {
        for (int i : numberArray) {
            if (isSimple(i)) {
                System.out.print(i + " ");
            }
        }
    }
}