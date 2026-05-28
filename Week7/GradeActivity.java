public class GradeActivity
{
    private double score;
    private String name;

    public GradeActivity(){}

    public void setNama(String n){
		name = n;
    }
    public String getNama(){
        return name;
    }
    public void setScore(double s){
        score = s;
    }
    public double getScore(){
        return score;
    }
    public char getGrade(){
        if(score >= 70)
            return 'A';
        else
            return 'E';
    }
}

class GradeActivityDemo
{
    public static void main(String[] args){
        GradeActivity ga = new GradeActivity();
        ga.setNama("Alexander");
        ga.setScore(100);

        System.out.println("Name : " + ga.getNama());
        System.out.println("Score: " + ga.getScore());
        System.out.println("Grade: " + ga.getGrade());
    }
}