import java.util.Arrays;
/**
 * The ArrayMethods class provides methods for working with an internal
 * integer array. These include counting elements, calculating sums and 
 * averages, finding maximum values and their indexes, locating
 * first/last/all occurrences of a key, copying arrays, reversing arrays,
 * and printing arrays.
 *
 * @author Gabby Orio gorio@student.sdccd.edu
 * @version 11/13/25
 */
public class ArrayMethods
{
    private int[] myArray = {7, 8, 8, 3, 4, 9, 8, 7};
    /**
     * Counts the number of values in the array using an enhanced for-loop
     * and a simple accumulator.
     *
     * @return the number of elements in the array
     */
    public int count()
    {
        int counter = 0;
        for (int value : myArray) {
            counter++;
        }
        return counter;
    }
    
    /**
     * Computes and returns the sum of all values in the array.
     *
     * @return the total sum of the array elements
     */
    public int sum()
    {
        int sum = 0;
        for (int value : myArray) {
            sum += value;
        }
        return sum;
    }
    
    /**
     * Calculates and returns the average of the array as a double.
     *
     * @return the average of the array values
     */
    public double average()
    {
        return (double)sum() / count();
    }
    
    /**
     * Finds and returns the largest integer stored in the array.
     *
     * @return the maximum value in the array
     */
    public int findMax()
    {
        int max = myArray[0];
        for (int value : myArray) {
            if (value > max) {
                max = value;
            }
        }
        return max;
    }
    
    /**
     * Finds and returns the index of the largest value in the array
     * (its first occurence)
     *
     * @return the index of the maximum value, -1 if not found
     */
    public int findIndexOfMax() {
        int max = findMax();
        for (int i = 0; i < count(); i++) {
            if (myArray[i] == max) {
                return i;
            }
        }
        return -1;
    }
    
    /**
     * Prints an int array, nicely formatted
     * @param inArray int array to print
     */
    public void print(int[ ] inArray)
    {
        System.out.print("{");
        int i;
        // print elements before the last, separated by commas
        for (i = 0; i < inArray.length - 1; i++) {
            System.out.print(inArray[i] + ", ");
        }
        // print last element. Careful here to handle length 0
        if (inArray.length > 0) {
            System.out.print(inArray[i]);
        }
        System.out.println("}");
    }
    
    /**
     * Returns the internal array myArray
     *
     * @return the myArray array
     */
    public int[] getArray() {
        return myArray;
    }
    
    /**
     * Creates and returns a copy of the array using Arrays.copyOf().
     *
     * @return a new array containing the same values as myArray
     */
    public int[] copyArray() {
        return Arrays.copyOf(myArray, myArray.length);
    }
    
    /**
     * Finds and returns the index of the last occurrence of key
     *
     * @param key the value to search for
     * @return the index of the last occurrence of key, -1 if not found
     */
    public int findLast(int key) {
        for (int i = count() - 1; i >= 0; i--) {
            if (myArray[i] == key) {
                return i;
            }
        }
        return -1;
    }
    
    /**
     * Finds all occurrences of key and returns a new array containing the indexes.
     *
     * @param key the value to search for
     * @return an int array containing the indexes of every occurrence,
     *         or an empty array (length 0) if key is not found
     */
    public int[] findAll(int key) {
        int count = 0;
        for (int value : myArray) {
            if (value == key) {
                count++;
            }
        }
        
        // if there are no occurrences of key
        if (count == 0) {
            return new int[0];
        }
        
        int[] result = new int[count];
        int index = 0;
        for (int i = 0; i < myArray.length; i++) {
            if (myArray[i] == key) {
                result[index] = i;
                index++; // move to next slot
            }
        }
        return result;
    }
    
    /**
     * Reverses the elements of an input array and returns the reversed array.
     *
     * @param inArray the array to reverse
     * @return the same array, now reversed
     */
    public int[] reverseArray(int[] inArray)
    {
        int left = 0;
        int right = count() - 1;
        
        while (left < right) {
            int temp = inArray[left];
            inArray[left] = inArray[right];
            inArray[right] = temp;
            left++;
            right--;
        }
        return inArray;
    }
}