package collections;

import java.util.Stack;

/**
 * A simple number sorter based on the use of two stacks.
 *
 * @author mdixon (adapted for SSD 2026 by Sudan Pudasaini)
 */
public class NumberSorter {

    /**
     * Sorts the given array of integers into order, then outputs to the console.
     *
     * @param numbers   the numbers to be sorted and output.
     * @param ascending true for ascending order, false for descending.
     */
    public void sort(int[] numbers, boolean ascending) {
        Stack<Integer> srcStack = new Stack<>();
        Stack<Integer> destStack = new Stack<>();

        for (int number : numbers) {
            srcStack.push(number);
        }

        while (!srcStack.isEmpty()) {
            int next = srcStack.pop();

            while (!destStack.isEmpty()
                    && (ascending ? destStack.peek() > next : destStack.peek() < next)) {
                srcStack.push(destStack.pop());
            }

            destStack.push(next);
        }

        StringBuilder result = new StringBuilder("Sorted:");
        for (int number : destStack) {
            result.append(" ").append(number);
        }
        System.out.println(result);
    }
}
