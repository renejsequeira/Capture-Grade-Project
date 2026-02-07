import java.util.Scanner;

public class thirdAssignment {

	public static void main(String[] args) {
		
		
	Double Total = 0.0,Grade,Average = 0.0,Maximum =0.0,Minimum = 0.0;
	Scanner input = new Scanner(System.in);
	
	
	
	for(int count = 0; count < 10; count++) {
		System.out.println("Enter a grade: ");
		
		Grade = input.nextDouble();
		Minimum = Grade;
		Maximum = Grade;
		Total += Grade;
		if (Grade < Minimum) {
			Minimum = Grade;
		}
		else if(Grade > Maximum) {
			Maximum = Grade;
		}
	}
	input.close();
	Average = Total / 10;
	
	System.out.println("The Average Grade is: " + Average);
	System.out.println("The Maximum Grade is: " + Maximum);
	System.out.println("The Minimum Grade is: " + Minimum);

	}

}
