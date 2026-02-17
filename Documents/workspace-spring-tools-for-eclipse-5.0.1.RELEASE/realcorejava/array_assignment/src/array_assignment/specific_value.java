package array_assignment;

import java.util.Scanner;

public class specific_value {

    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50};

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value to search in array: ");
        int valueToFind = sc.nextInt();

        boolean found = false;

        for (int num : numbers) {
            if (num == valueToFind) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Value " + valueToFind + " exists in the array.");
        } else {
            System.out.println("Value " + valueToFind + " does NOT exist in the array.");
        }

        sc.close();
    }
}
