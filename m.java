import java.util.ArrayList;

public class RemovePrimes {

    public static boolean isPrime(int num) {
        if (num <= 1)
            return false;

        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0)
                return false;
        }
        return true;
    }

    public static ArrayList<Integer> removePrimes(ArrayList<Integer> list) {
        ArrayList<Integer> result = new ArrayList<>();

        for (int num : list) {
            if (!isPrime(num)) {
                result.add(num);
            }
        }
        return result;
    }

    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);
        numbers.add(6);
        numbers.add(7);
        numbers.add(8);

        System.out.println("Original List: " + numbers);

        ArrayList<Integer> updatedList = removePrimes(numbers);

        System.out.println("After Removing Primes: " + updatedList);
    }
}
