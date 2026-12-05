import java.io.*;
import java.util.*;

public class GradeAnalyzer {

  public static void main(String[] args) {

      if (args.length < 1 || args.length > 2) {
    System.out.println("Usage: java GradeAnalyzer <scores-file> [report-file]");
    return;
  }

  String inputFile = args[0];
  String outputFile = args.length == 2 ? args[1] : "report.txt";

    // Step 1: read scores from file
    ArrayList<Integer> scores = readScores(inputFile);
    // Step 2: calculate statistics
    double avg = calculateAverage(scores);
    // Step 3: write and print report
    int high = scores.isEmpty() ? 0 : scores.stream().max(Integer::compare).get();
    System.out.println("High score: " + high);
    int low = scores.isEmpty() ? 0 : scores.stream().min(Integer::compare).get();
    System.out.println("Low score: " + low);
    System.out.println("Average score: " + avg);
    writeReport(scores, avg, high, low, outputFile);
  }

  // Returns a list of valid scores read from the file
  public static ArrayList<Integer> readScores(String filename) { 
    // your code here
    ArrayList<Integer> scores = new ArrayList<>();
    try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
      String line;
      while ((line = br.readLine()) != null) {
        try {
          if (line.trim().isEmpty()) {
            continue; // Skip empty lines
          } else {
            int score = Integer.parseInt(line.trim());
            if (score >= 0 && score <= 100) {
              scores.add(score);
            }
          }
        } catch (NumberFormatException e) {
          // Ignore invalid scores
          System.err.println("Invalid score: " + line + " (not an integer) " + e.getMessage());
        }
      }
    } catch (IOException e) {
      System.err.println("Error reading file: " + e.getMessage());
    }
    return scores;
  }

  // Returns the average of a list of scores, or 0.0 if the list is empty
  public static double calculateAverage(ArrayList<Integer> scores) {
    // your code here
    if (scores.isEmpty()) {
      return 0.0;
    }
    int sum = 0;
    for (int score : scores) {
      sum += score;
    }
    return (double) sum / scores.size();
  }

  // Writes and prints the report
  public static void writeReport(ArrayList<Integer> scores,
      double avg, int high, int low,
      String outputFile) {
    // your code here
    BufferedWriter writer = null;
    try {
      writer = new BufferedWriter(new FileWriter(outputFile));
      writer.write("=== Grade Analysis Report ===\n");
  
      writer.write(String.format("Total scores processed: %d%n", scores.size()));
      writer.write(String.format("Invalid scores ignored: %d%n", scores.size() - scores.stream().filter(s -> s >= 0 && s <= 100).count()));
    writer.write("\n");
      writer.write(String.format("Average score: %.2f%n", avg));
      writer.write(String.format("Highest score: %d%n", high));
      writer.write(String.format("Lowest score: %d%n", low));
    writer.write("\n");
      writer.write("Grade distribution:\n");

      Map<String, Integer> gradeDistribution = new HashMap<>();
      for (int score : scores) {
        String grade = getGrade(score);
        gradeDistribution.put(grade, gradeDistribution.getOrDefault(grade, 0) + 1);
      }
      for (Map.Entry<String, Integer> entry : gradeDistribution.entrySet()) {
        if("A".equalsIgnoreCase(entry.getKey())){
          writer.write(String.format("%s (90-100): %d%n", entry.getKey(), entry.getValue()));
        }else if("B".equalsIgnoreCase(entry.getKey())){
          writer.write(String.format("%s (80-89): %d%n", entry.getKey(), entry.getValue()));
        }else if("C".equalsIgnoreCase(entry.getKey())){
          writer.write(String.format("%s (70-79): %d%n", entry.getKey(), entry.getValue()));
        }else if("D".equalsIgnoreCase(entry.getKey())){
          writer.write(String.format("%s (60-69): %d%n", entry.getKey(), entry.getValue()));
        }else if("F".equalsIgnoreCase(entry.getKey())){
          writer.write(String.format("%s (below 60): %d%n", entry.getKey(), entry.getValue()));
        }
      }

    } catch (IOException e) {
      System.err.println("Error writing to file: " + e.getMessage());
    } finally {
      if (writer != null) {
        try {
          writer.close();
        } catch (IOException e) {
          System.err.println("Error closing file: " + e.getMessage());
        }
      }
    }
  }

  private static String getGrade(int score) {
    return switch (score / 10) {
      case 10, 9 -> "A";
      case 8 -> "B";
      case 7 -> "C";
      case 6 -> "D";
      default -> "F";
    };
  }
}