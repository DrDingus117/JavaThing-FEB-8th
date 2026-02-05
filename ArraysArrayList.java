import java.util.ArrayList;

public class ArraysArrayList {

    public static void main(String[] args) {

        // -------------------------
        // Arrays vs ArrayList
        // -------------------------

        // int[] array with 5 numbers
        int[] numbersArray = {1, 2, 3, 4, 5};

        System.out.println("Array elements:");
        for (int i = 0; i < numbersArray.length; i++) {
            System.out.print(numbersArray[i] + " ");
        }
        System.out.println("\nArray length: " + numbersArray.length);

        // ArrayList<Integer> with same 5 numbers
        ArrayList<Integer> numbersList = new ArrayList<>();
        numbersList.add(1);
        numbersList.add(2);
        numbersList.add(3);
        numbersList.add(4);
        numbersList.add(5);

        System.out.println("\nArrayList elements:");
        System.out.println(numbersList);
        System.out.println("ArrayList size: " + numbersList.size());

        // Trying to "grow" an array is not possible because arrays have fixed size
        // numbersArray[5] = 6; // This would cause an error

        // But ArrayList can grow
        numbersList.add(6);
        System.out.println("ArrayList after adding another number: " + numbersList);

        // When to use Array vs ArrayList:
        // Use arrays when size is fixed and performance matters.
        // Use ArrayList when you need dynamic resizing and flexibility.

        // -------------------------
        // Generics (Type Safety)
        // -------------------------

        ArrayList<String> names = new ArrayList<>();
        names.add("Alice");
        names.add("Bob");
        names.add("Charlie");

        // names.add(10); // Not allowed because this ArrayList only accepts Strings

        // -------------------------
        // Iteration Patterns
        // -------------------------

        System.out.println("\nArray using traditional for loop:");
        for (int i = 0; i < numbersArray.length; i++) {
            System.out.println(numbersArray[i]);
        }

        System.out.println("\nArray using enhanced for-each loop:");
        for (int num : numbersArray) {
            System.out.println(num);
        }

        System.out.println("\nArrayList using traditional for loop:");
        for (int i = 0; i < numbersList.size(); i++) {
            System.out.println(numbersList.get(i));
        }

        System.out.println("\nArrayList using while loop:");
        int i = 0;
        while (i < numbersList.size()) {
            System.out.println(numbersList.get(i));
            i++;
        }
    }
}
