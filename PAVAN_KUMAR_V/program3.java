// Problem-3: With a single integer as the input, generate the following until a = x [series of numbers as shown in below examples]
 
//   Output: (examples)
//     1) input a = 1, then output : 1
//     2) input a = 2, then output : 1
//     3) input a = 3, then output : 1, 3, 5
//     4) input a = 4, then output : 1, 3, 5
//     5) input a = 5, then output : 1, 3, 5, 7, 9
//     6) input a = 6, then output : 1, 3, 5, 7, 9
//     .
//     .
//     7) input a = x, then output : 1, 3, 5, 7, .......

import java.util.Scanner;
public class program3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int a = scanner.nextInt();
        
        StringBuilder output = new StringBuilder();
        int limit = (a % 2 == 0) ? a - 1 : a; 
        
        for (int i = 0; i < limit; i++) {
            int oddNumber = 2 * i + 1;
            output.append(oddNumber);
            if (i < limit - 1) {
                output.append(", ");
            }
        }
        
        System.out.println("Output: " + output.toString());
        scanner.close();
    }
}