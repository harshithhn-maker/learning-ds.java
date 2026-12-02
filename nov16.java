import java.util.Scanner;

public class nov16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // 1. Ask for the size of the array
        System.out.println("Enter the size of the array:");
        int size = sc.nextInt();
        
        // 2. Initialize the array
        int[] arr = new int[size];
        
        // 3. Take user input for each element
        System.out.println("Enter " + size + " numbers for the array:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        
        // 4. Print the lonely integer
        System.out.println("Lonely integer: " + ars(arr));
        
        sc.close();
    }

    // Method to find the lonely integer using XOR
    public static int ars(int[] arr) {
        int result = 0;
        for (int num : arr) {
            result ^= num;
        }
        return result;
    }
}
