public class FinalExam extends GradeActivity
{
	private int numberOfQuestion;
	private int numberOfMiss;
	double pointsPerQuestion;
	
	public FinalExam(int questions, int missed)
	{
			numberOfQuestion=questions;
			numberOfMiss=missed;
	}
	public double getPointsPerQuestion()
	{	
			return numberOfQuestion*pointsPerQuestion;
	}
	public int getNumberMissed()
	{
		return numberOfMiss;
	}
}

class FinalExamDemo
{
	public static void main(String[] args)
	{
		FinalExam fe=new FinalExam(7,3);
		fe.pointsPerQuestion=10;
		System.out.println("Point : " + fe.getPointsPerQuestion());
		System.out.println("Missed: " + fe.getNumberMissed());
		fe.setScore(fe.getPointsPerQuestion());
		System.out.println("Grade : " + fe.getGrade());
	}

}