import java.util.Scanner;

public class CourseGrader{
	public static void main(String[] args){
	
	Scanner input = new Scanner(System.in);

	System.out.println("Enter number of students: ");
	int studentsLength = input.nextInt();

	System.out.println("Enter number of quizzes: ");	
	int quizLength = input.nextInt();

	int[][] studentGrid = new int[studentsLength][quizLength];

	int studentCount = 1;
	for(int outerIndex = 0;outerIndex<studentsLength;outerIndex++){
		int quizCount = 1;
		for(int innerIndex = 0;innerIndex<quizLength;innerIndex++){
			System.out.printf("Student %d:Score for Quiz %d : %n",studentCount, quizCount);
			int quiz = input.nextInt();
				if(quiz>100 || quiz<0){
				while(quiz>100 || quiz<0){
					System.out.println("Enter a valid score boss: ");
					quiz = input.nextInt();
				}
				}
			studentGrid[outerIndex][innerIndex] = quiz;
			quizCount++;
		}
	studentCount++;
	}
	System.out.println("\n---------------GRADE REPORT-----------------");
	System.out.printf("%-15s", "Student");

		for(int quizIndex = 0; quizIndex < quizLength; quizIndex++){
			System.out.printf("%-12s", "QZ " + (quizIndex + 1));
		}
	System.out.println();
	for(int outerIndex = 0; outerIndex < studentsLength; outerIndex++){
		System.out.printf("%-15s", "Student " + (outerIndex + 1));
		for(int innerIndex = 0; innerIndex < quizLength; innerIndex++){
			System.out.printf("%-12d", studentGrid[outerIndex][innerIndex]);
		}
	System.out.println();
}

	System.out.println("\n--------------------QUIZ REPORT--------------------");

	double highestAverage = 0;
	int highestQuiz = 0;

	for(int innerIndex = 0; innerIndex < quizLength; innerIndex++){
		int totalScore = 0;
		for(int outerIndex = 0; outerIndex < studentsLength; outerIndex++){
			totalScore += studentGrid[outerIndex][innerIndex];
		}
		double quizAverage = (double) totalScore / studentsLength;
		System.out.printf("Quiz %d Average: %.2f%n", innerIndex + 1, quizAverage);
			if(quizAverage > highestAverage){
				highestAverage = quizAverage;
				highestQuiz = innerIndex + 1;
			}
	}

System.out.printf("%nQuiz %d has the highest average of %.2f%n", highestQuiz, highestAverage);
	}
}