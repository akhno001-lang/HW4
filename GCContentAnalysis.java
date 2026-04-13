//Written by Akhno001 and Akhno002
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class GCContentAnalysis {

    public static String parseFasta(String filePath) {
        String sequence = "";

        try (Scanner fileScanner = new Scanner(new File(filePath))) {
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine().trim();

            
                if (line.startsWith(">")) {        // Ignore FASTA header lines
                    continue;
                }

                
                sequence += line.replaceAll("\\s+", "").toUpperCase();    // Remove whitespace and convert to uppercase
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: Could not find the file at " + filePath);
        }

        return sequence;
    }

    public static double calculateGCPercent(String chunk) {
        int gcCount = 0;

        for (int i = 0; i < chunk.length(); i++) {
            char base = chunk.charAt(i);
            if (base == 'G' || base == 'C') {
                gcCount++;
            }
        }

        return (gcCount * 100.0) / chunk.length();
    }

    public static void main(String[] args) {
       String intronFile = "Human_TP53_Introns .fasta";
        String exonFile = "Human_TP53_Exons.fasta";

        String intronSequence = parseFasta(intronFile);
        String exonSequence = parseFasta(exonFile);

        int windowSize = 50;
        int minLength = Math.min(intronSequence.length(), exonSequence.length());

        try (PrintWriter writer = new PrintWriter("gc_data.csv")) {
        
            writer.println("Window_Index,intron_GC_percentage,exon_GC_percentage"); // CSV header

            for (int i = 0; i + windowSize <= minLength; i += windowSize) {
                String intronChunk = intronSequence.substring(i, i + windowSize);
                String exonChunk = exonSequence.substring(i, i + windowSize);

                double intronGC = calculateGCPercent(intronChunk);
                double exonGC = calculateGCPercent(exonChunk);

                writer.printf("%d,%.2f,%.2f%n", i, intronGC, exonGC);
            }

            System.out.println("GC content data written to gc_data.csv");

        } catch (FileNotFoundException e) {
            System.out.println("Error: Could not write to gc_data.csv");
        }
    }
}