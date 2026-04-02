import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class QuizSolver {
    public static void main(String[] args) {
        try {
            int[] data = readFile("split.txt");
            
            int list1Count = 0;
            int list2Count = 0;
            boolean toggle = true; 
            
            if (data.length == 0) return;

            for (int i = 0; i < data.length; i++) {
                if (toggle) {
                    list1Count++;
                } else {
                    list2Count++;
                }

                if (i < data.length - 1 && data[i] > data[i + 1]) {
                    toggle = !toggle; 
                }
            }

            System.out.println("Total elements: " + data.length);
            System.out.println("Elements in the FIRST list: " + list1Count);
            System.out.println("Elements in the SECOND list: " + list2Count);

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static int[] readFile(String fileName) throws IOException {
        File inputFile = new File(fileName);
        Scanner fileScan = new Scanner(inputFile);
        int size = fileScan.nextInt(); 
        int[] nums = new int[size];
        for (int i = 0; i < size && fileScan.hasNextInt(); i++) {
            nums[i] = fileScan.nextInt();
        }
        fileScan.close();
        return nums;
    }
}