import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

// Run this main method for the Extra Credit mutation finder.
public class HBBMutationFinder {

    public static String parseFasta(String filePath) {
        String sequence = "";

        try (Scanner fileScanner = new Scanner(new File(filePath))) {
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine().trim();

                if (line.startsWith(">")) {
                    continue;
                }

                sequence += line.replaceAll("\\s+", "").toUpperCase();
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: Could not find the file at " + filePath);
        }

        return sequence;
    }

    public static boolean isStopCodon(String codon) {
        return codon.equals("TAA") || codon.equals("TAG") || codon.equals("TGA");
    }

    public static void findMutation(String healthy, String diseased) {
        int minLength = Math.min(healthy.length(), diseased.length());

        for (int i = 0; i < minLength; i++) {
            if (healthy.charAt(i) != diseased.charAt(i)) {
                int codonStart = (i / 3) * 3;

                if (codonStart + 3 > minLength) {
                    System.out.println("Mutation found, but codon could not be fully read.");
                    return;
                }

                String healthyCodon = healthy.substring(codonStart, codonStart + 3);
                String diseasedCodon = diseased.substring(codonStart, codonStart + 3);

                if (isStopCodon(diseasedCodon)) {
                    System.out.println("Mutation found at Index " + codonStart
                            + ". Healthy codon " + healthyCodon
                            + " changed to Stop Codon " + diseasedCodon + ".");
                } else {
                    System.out.println("Mutation found at Index " + codonStart
                            + ". Healthy codon " + healthyCodon
                            + " changed to diseased codon " + diseasedCodon + ".");
                }

                return;
            }
        }

        if (healthy.length() != diseased.length()) {
            System.out.println("Sequences differ in length, but no base mismatch was found in the shared region.");
        } else {
            System.out.println("No mutation found.");
        }
    }

    public static void main(String[] args) {
        String healthyFile = "Human_HGG_Exons_Healthy.fasta";
        String diseasedFile = "Human_HGG_Exons_Diseased.fasta";

        String healthySequence = parseFasta(healthyFile);
        String diseasedSequence = parseFasta(diseasedFile);

        if (healthySequence.isEmpty() || diseasedSequence.isEmpty()) {
            System.out.println("Error: One or both sequences could not be read.");
            return;
        }

        findMutation(healthySequence, diseasedSequence);
    }
}