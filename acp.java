import java.util.ArrayList;

public class ArrayListDemo {
    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

        System.out.println("ArrayList after adding elements:");
        System.out.println(numbers);

        System.out.println("\nElement at index 2: " + numbers.get(2));

        numbers.set(1, 25);
        System.out.println("\nArrayList after updating index 1:");
        System.out.println(numbers);

        numbers.remove(3);
        System.out.println("\nArrayList after removing element at index 3:");
        System.out.println(numbers);

        System.out.println("\nSize of ArrayList: " + numbers.size());

        System.out.println("\nTraversing ArrayList:");
        for (int num : numbers) {
            System.out.println(num);
        }
    }
}
