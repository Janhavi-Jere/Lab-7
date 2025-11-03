import java.util.Arrays;

/**
 * The ArrayMethods class does operations for integer arrays like sums, averages, max, etc.
 *
 * @author Janhavi Jere
 * @version v1.0
 * @since 11/2/2025
 */
public class ArrayMethods {
    private int[] myArray = {7, 8, 8, 3, 4, 9, 8, 7};

    /**
     * This method returns the count for elements in the array.
     * @return the number of elements in myArray
     */
    public int count() {
        int counter = 0;
        
        for (int num : myArray) {
            counter++;
        }
        
        return counter;
    }

    /**
     * This method returns the addition of all integers in the array.
     * @return the sum of elements of myArray
     */
    public int sum() {
        int total = 0;
        
        for (int num : myArray) {
            total += num;
        }
        
        return total;
    }

    /**
     * This method returns the average value of the integers in the array.
     * @return the average of elements of myArray
     */
    public double average() {
        return (double) sum() / count();
    }

    /**
     * This method calculates and returns the max integer value in the array.
     * @return the largest value in myArray
     */
    public int findMax() {
        int max = myArray[0];
        
        for (int num : myArray) {
            if (num > max) {
                max = num;
            }
        }
        
        return max;
    }

    /**
     * This method finds and returns the index of the max value in the array.
     * @return the index of the largest value in myArray
     */
    public int findIndexOfMax() {
        int max = myArray[0];
        int index = 0;
        
        for (int i = 1; i < myArray.length; i++) {
            if (myArray[i] > max) {
                max = myArray[i];
                index = i;
            }
        }
        
        return index;
    }

    /**
     * This method prints the integer array in proper formatting.
     * @param inArray the integer array to print
     */
    public void print(int[] inArray) {
        System.out.print("{");
        int i;
        
        for (i = 0; i < inArray.length - 1; i++) {
            System.out.print(inArray[i] + ", ");
        }
        
        if (inArray.length > 0)
            System.out.print(inArray[i]);
            
        System.out.println("}");
    }

    /**
     * This method finds the last index of a given key value in the array.
     * @param key the target value to search for
     * @return the index of the last occurrence of key, or -1 if not found
     */
    public int findLast(int key) {
        for (int i = myArray.length - 1; i >= 0; i--) {
            if (myArray[i] == key) {
                return i;
            }
        }
        
        return -1;
    }

    /**
     * This method finds all indexes where a given key value is present in the array.
     * @param key the target value to search for
     * @return an integer array containing all indexes where key occurs, or an empty array
     * if key is not found
     */
    public int[] findAll(int key) {
        int count = 0;
        
        for (int num : myArray) {
            if (num == key) {
                count++;
            }
        }

        if (count == 0) {
            return new int[0];
        }

        int[] indexes = new int[count];
        int j = 0;
        
        for (int i = 0; i < myArray.length; i++) {
            if (myArray[i] == key) {
                indexes[j++] = i;
            }
        }
        
        return indexes;
    }

    /**
     * This returns the array from this class.
     * @return myArray instance variable
     */
    public int[] getArray() {
        return myArray;
    }

    /**
     * This returns a copy of the array using the method of Arrays.copyOf().
     *
     * @return a copy of myArray
     */
    public int[] copyArray() {
        return Arrays.copyOf(myArray, myArray.length);
    }

    /**
     * This method reverses the order of the inputted integer array.
     * @param inArray the integer array to reverse
     * @return the reversed array
     */
    public int[] reverseArray(int[] inArray) {
        int left = 0;
        int right = inArray.length - 1;
        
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
