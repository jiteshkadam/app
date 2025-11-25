package practical10;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ReviewerTest36 {
    @Test
    @Parameters({"reviewer1_marks", "reviewer2_marks"})
    public void calculateAverage(double marks1, double marks2) {
        double average = (marks1 + marks2) / 2.0;
        System.out.println("Reviewer 1 Marks: " + marks1);
        System.out.println("Reviewer 2 Marks: " + marks2);
        System.out.println("Average Marks: " + average);

        if (average > 4.0) {
            System.out.println("Result: Shortlisted");
        } else {
            System.out.println("Result: Not Shortlisted");
        }
    }
}