package array_assignment;

import java.util.Scanner;

public class Index_of_array {

    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50};

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value to find its index in array: ");
        int valueToFind = sc.nextInt();

        int index = -1;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == valueToFind) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            System.out.println("Value " + valueToFind + " found at index: " + index);
        } else {
            System.out.println("Value " + valueToFind + " not found in the array.");
        }

        sc.close();
    }
}
