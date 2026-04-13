//Written by Akhno001 and Akhno002
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class HW4 {

    public static String parseFasta(String filePath) {
        String sequence = "";

        try (Scanner fileScanner = new Scanner(new File(filePath))) {
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine().trim();

                // Ignore FASTA header lines
                if (line.startsWith(">")) {
                    continue;
                }

                // Remove whitespace and make uppercase
                sequence += line.replaceAll("\\s+", "").toUpperCase();
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: Could not find the file at " + filePath);
        }

        return sequence;
    }

    public static HashMap<String, Integer> getKmerFrequencies(String sequence, int k) {
        HashMap<String, Integer> kmerCounts = new HashMap<>();

        for (int i = 0; i <= sequence.length() - k; i++) {
            String kmer = sequence.substring(i, i + k);
            kmerCounts.put(kmer, kmerCounts.getOrDefault(kmer, 0) + 1);
        }

        return kmerCounts;
    }

    public static LinkedHashMap<String, Integer> sortByValue(HashMap<String, Integer> hm) {
        List<Map.Entry<String, Integer>> list = new LinkedList<>(hm.entrySet());

        Collections.sort(list, new Comparator<Map.Entry<String, Integer>>() {
            @Override
            public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
                return o1.getValue().compareTo(o2.getValue());
            }
        });

        LinkedHashMap<String, Integer> sortedMap = new LinkedHashMap<>();
        for (Map.Entry<String, Integer> entry : list) {
            sortedMap.put(entry.getKey(), entry.getValue());
        }

        return sortedMap;
    }

    public static void printTopAndBottomFive(Map<String, Integer> sortedMap, String label) {
        ArrayList<String> keys = new ArrayList<>(sortedMap.keySet());
        int size = keys.size();

        System.out.println("\n==============================");
        System.out.println(label);
        System.out.println("==============================");

        System.out.println("Top 5 k-mers:");
        for (int i = size - 1; i >= Math.max(0, size - 5); i--) {
            String key = keys.get(i);
            System.out.println(key + " -> " + sortedMap.get(key));
        }

        System.out.println("\nBottom 5 k-mers:");
        for (int i = 0; i < Math.min(5, size); i++) {
            String key = keys.get(i);
            System.out.println(key + " -> " + sortedMap.get(key));
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first .fasta file path: ");
       String file1 = input.nextLine().trim();
        String DNAseq1 = parseFasta(file1);

        System.out.print("Enter second .fasta file path: ");
       String file2 = input.nextLine().trim();
        String DNAseq2 = parseFasta(file2);

        System.out.print("Enter k-mer size (for example 3 or 5): ");
        int k = input.nextInt();

        if (k <= 0 || k > DNAseq1.length() || k > DNAseq2.length()) {
            System.out.println("Error: invalid k value.");
            input.close();
            return;
        }

        HashMap<String, Integer> kmerMap1 = getKmerFrequencies(DNAseq1, k);
        HashMap<String, Integer> kmerMap2 = getKmerFrequencies(DNAseq2, k);

        LinkedHashMap<String, Integer> sortedMap1 = sortByValue(kmerMap1);
        LinkedHashMap<String, Integer> sortedMap2 = sortByValue(kmerMap2);

        printTopAndBottomFive(sortedMap1, "Human TP53 Exons");
        printTopAndBottomFive(sortedMap2, "Zebrafish TP53 Exons");

        input.close();
    }
}