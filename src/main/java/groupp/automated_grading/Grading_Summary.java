package groupp.automated_grading;
import java.util.Scanner;

public class Grading_Summary {
        public static void main(String[] args) {
            
          Scanner input = new Scanner(System.in);

          // Array to count how many students scored each grade (index 1–9)
          int[] gradeCount = new int[10]; // gradeCount[1] → number of students with grade 1, etc.

          int student = 1;
          while (student <= 5) {
              System.out.print("Enter score for student " + student + ": ");
              int score = input.nextInt();

                        int grade;
                        String remark;

                        // Determine grade and remark
                        if (score >= 80 && score <= 100) {
                            grade = 1;
                            remark = "D1";
                        } else if (score >= 75 && score <= 79) {
                            grade = 2;
                            remark = "D2";
                        } else if (score >= 66 && score <= 74) {
                            grade = 3;
                            remark = "C3";
                        } else if (score >= 60 && score <= 65) {
                            grade = 4;
                            remark = "C4";
                        } else if (score >= 50 && score <= 59) {
                            grade = 5;
                            remark = "C5";
                        } else if (score >= 45 && score <= 49) {
                            grade = 6;
                            remark = "C6";
                        } else if (score >= 35 && score <= 44) {
                            grade = 7;
                            remark = "P7";
                        } else if (score >= 30 && score <= 34) {
                            grade = 8;
                            remark = "P8";
                        } else {
                            grade = 9;
                            remark = "F";
                        }

              // Display individual result
              System.out.println("Student " + student + " → Score: " + score + ", Grade: " + grade + ", Remark: " + remark);

              // Update grade count
              gradeCount[grade]++;

              student++;
          }

          // Display summary
          System.out.println("\n--- Summary of Grades ---");
          for (int i = 1; i <= 9; i++) {
              System.out.println("Grade " + i + ": " + gradeCount[i] + " student(s)");
          }

          input.close();
      }
  }



