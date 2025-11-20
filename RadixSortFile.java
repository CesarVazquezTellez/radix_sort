import java.io.*;
import java.util.*;

public class RadixSortFile {

    private static final String BASE_PATH = "C:\\archivos\\";

    public static void main(String[] args) {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        try {
            System.out.println("Ingresa el nombre del archivo de entrada:");
            String inputFile = br.readLine();

            System.out.println("Ingresa el nombre del archivo de salida:");
            String outputFile = br.readLine();

            String inputPath = BASE_PATH + inputFile;
            String outputPath = BASE_PATH + outputFile;

            List<Integer> numbers = readNumbersFromFile(inputPath);
            int[] array = numbers.stream().mapToInt(i -> i).toArray();

            radixSort(array);

            writeNumbersToFile(array, outputPath);

            System.out.println("Archivo generado: " + outputPath);

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static List<Integer> readNumbersFromFile(String filename) throws IOException {
        List<Integer> numbers = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(filename));
        String line;

        while ((line = br.readLine()) != null) {
            String[] parts = line.trim().split("\\s+");
            for (String p : parts) {
                numbers.add(Integer.parseInt(p));
            }
        }
        br.close();
        return numbers;
    }

    public static void radixSort(int[] arr) {
        int max = getMax(arr);

        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingSort(arr, exp);
        }
    }

    public static int getMax(int[] arr) {
        int max = arr[0];
        for (int num : arr) {
            if (num > max) max = num;
        }
        return max;
    }

    public static void countingSort(int[] arr, int exp) {
        int[] output = new int[arr.length];
        int[] count = new int[10];

        for (int num : arr) {
            int digit = (num / exp) % 10;
            count[digit]++;
        }

        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        for (int i = arr.length - 1; i >= 0; i--) {
            int digit = (arr[i] / exp) % 10;
            output[count[digit] - 1] = arr[i];
            count[digit]--;
        }

        System.arraycopy(output, 0, arr, 0, arr.length);
    }

    public static void writeNumbersToFile(int[] arr, String filename) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(filename));
        for (int num : arr) {
            bw.write(num + "\n");
        }
        bw.close();
    }
}
