import java.util.Scanner;

public class Main {
    Scanner scanner = new Scanner(System.in);
    int[][] grades = new int[5][3];
    String[] students = new String[5];

    public void enterStudents() {
        for (int i = 0; i < students.length; i++) {

            System.out.print("Enter student " + (i + 1) + " name: ");
            students[i] = scanner.next();

            for (int j = 0; j < grades[i].length; j++) {

                do {
                    System.out.print("Enter Subject " + (j + 1) + " grade: ");
                    grades[i][j] = scanner.nextInt();

                    if (grades[i][j] < 0 || grades[i][j] > 100) {
                        System.out.println("Invalid grade.");
                    }

                } while (grades[i][j] < 0 || grades[i][j] > 100);

            }

            System.out.println();
        }
    }

    public void menu() {
        System.out.println("===== Student Grade Management =====");
        System.out.println("1. Show All Students");
        System.out.println("2. Show All Students Grades");
        System.out.println("3. Search Student");
        System.out.println("4. Count Passed Students");
        System.out.println("5. Count average for each subject.");
        System.out.println("6. Show highest grade in each subject..");
        System.out.println("7. Show letter grades (A-F).");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");

    }

    public void showStudents() {
        System.out.println("All Students:");

        for (int i = 0; i < students.length; i++) {
            System.out.println((i + 1) + ". " + students[i]);
        }
    }

    public void showGrades() {

        System.out.println("Students Grades:");

        for (int i = 0; i < students.length; i++) {

            System.out.print(students[i] + " : ");

            for (int j = 0; j < grades[i].length; j++) {
                System.out.print(grades[i][j] + " ");
            }

            System.out.println();
        }
    }

    public void searchStudent() {

        System.out.print("Enter student name: ");
        String name = scanner.next();

        boolean found = false;

        for (int i = 0; i < students.length; i++) {

            if (students[i].equalsIgnoreCase(name)) {

                found = true;

                System.out.println("Student: " + students[i]);

                for (int j = 0; j < grades[i].length; j++) {
                    System.out.println("Subject " + (j + 1) + " : " + grades[i][j]);
                }

                break;
            }
        }

        if (!found) {
            System.out.println(" Student not found");
        }
    }

    public void countPassedStudents() {
        int stdPassed = 0;

        for (int i = 0; i < students.length; i++) {
            boolean pass = true;
            for (int j = 0; j < grades[i].length; j++) {
                if (grades[i][j] < 50)
                    pass = false;
                break;
            }
            if (pass) {
                stdPassed++;
            }


        }

        System.out.println("Passed Students: " + stdPassed);

    }

  public void countAvgEachSubject() {
      for (int j =0 ; j<3 ; j++)
      {
          double sum =0;
          for (int i = 0 ; i<grades.length ; i++)
          {
              sum += grades[i][j];
          }
          double average = sum / students.length;

          System.out.println("Subject " + (j + 1) + " Average = " + average);
      }
  }

  public void highestGrade(){
        for (int j = 0 ; j<3 ; j++)
        {
            double highest = grades[0][j];
            for (int i = 0 ; i<grades.length ; i++)
            {
                if(grades[i][j] > highest)
                    highest =grades[i][j] ;
            }
            System.out.println("Highest grade in Subject " + (j + 1) + " = " + highest);
        }
  }
  public String letterGrade(int grade) {

        if (grade >= 85)
            return "A";
        else if (grade >= 75)
            return "B";
        else if (grade >= 65)
            return "C";
        else if (grade >= 50)
            return "D";
        else
            return "F";
    }
    public void main() {

        enterStudents();
        int choice;

        do {
            menu();
            choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    showStudents();
                    break;

                case 2:
                    showGrades();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    countPassedStudents();
                    break;
                case 5:
                    countAvgEachSubject();
                    break;
                case 6 :
                    highestGrade();
                    break;
                case 7 :
                    System.out.println("Enter grade : ");
                    int grade = scanner.nextInt();
                    String letter = letterGrade(grade);
                    System.out.println("letter Grade is : " + letter);
                    break;

                case 0:
                    System.out.println("Thank you for using the Student Grade Management System.");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 0);


    }
}