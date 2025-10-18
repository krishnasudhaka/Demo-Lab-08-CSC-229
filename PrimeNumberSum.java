import java.util.LinkedList;

public class PrimeNumberSum {


    // method to check if a number is prime
    private static boolean isPrime(int num) {
        if (num <= 1) {
            return false;
        }
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }


    // method to check if a number contains the value/number 3
    public static boolean hasNum3(int num) {
        String string = String.valueOf(num);
        return string.contains("3");
    }


    public static void main(String[] args) {
        int n = 10000; // provide a example input size or n(it is less than 1,000,000)


        //provide linked list to hold all prime numbers
        LinkedList<Integer> primeNumbersList = new LinkedList<>();


        // Make sure the first linked list has prime numbers from 0 to n
        for (int i = 0; i <= n; i++) {
            if (isPrime(i)) {
                primeNumbersList.add(i);
            }
        }


        // Second linked list(List 2) to holds prime numbers with value/number 3
        LinkedList<Integer> primesWith3List = new LinkedList<>();


        // Move prime numbers with value/number 3 to the List 2(second list)
        // Reverse iterate to remove correct elements
        for (int i = primeNumbersList.size() - 1; i >= 0; i--) {
            int prime = primeNumbersList.get(i);
            if (hasNum3(prime)) {
                primesWith3List.addFirst(prime); // Add to front to maintain order if desired
                primeNumbersList.remove(i); // Remove from the original list
            }
        }


        // Calculate the sum of numbers in the second list
        long sumPrimesWith3 = 0;
        for (int num : primesWith3List) {
            sumPrimesWith3 += num;
        }


        System.out.println("Original Prime Numbers List (after moving): " + primeNumbersList);
        System.out.println("Prime Numbers containing digit '3': " + primesWith3List);
        System.out.println("Sum of Prime Numbers containing digit '3': " + sumPrimesWith3);
    }
}
