package array_assignment;

import java.util.Scanner;

public class remove_element {

    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50};

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value to remove from array: ");
        int valueToRemove = sc.nextInt();

        int count = 0;
        for (int num : numbers) {
            if (num == valueToRemove) {
                count++;
            }
        }

        if (count == 0) {
            System.out.println("Value not found in the array.");
        } else {
            int[] newArray = new int[numbers.length - count];
            int index = 0;
            for (int num : numbers) {
                if (num != valueToRemove) {
                    newArray[index++] = num;
                }
            }

            System.out.print("Array after removing " + valueToRemove + ": ");
            for (int num : newArray) {
                System.out.print(num + " ");
            }
        }

        sc.close();
    }
}
