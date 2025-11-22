// Problem-2: With a single integer as the input, generate the following until a = x [series of numbers as shown in below examples]
 
//   Output: (examples)
//     1) input a = 1, then output : 1
//     2) input a = 2, then output : 1, 3
//     3) input a = 3, then output : 1, 3, 5
//     4) input a = 4, then output : 1, 3, 5, 7
//     .
//     .
//     5) input a = x, then output : 1, 3, 5, 7,

import java.util.Scanner;
public class program2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int a = scanner.nextInt();
        
        StringBuilder output = new StringBuilder();
        for (int i = 0; i < a; i++) {
            int oddNumber = 2 * i + 1;
            output.append(oddNumber);
            if (i < a - 1) {
                output.append(", ");
            }
        }
        
        System.out.println("Output: " + output.toString());
        scanner.close();
    }
}