public class GradeCalculator {
    public static String calculateGrade(int marks) {
        return getGradeFromPercentage(marks);
    }

    public static String calculateGrade(int marks1, int marks2, int marks3) {
        double average = (marks1 + marks2 + marks3) / 3.0;
        return getGradeFromPercentage(average);
    }

    public static String calculateGrade(double percentage){
        return getGradeFromPercentage(percentage);
    }

    private static String getGradeFromPercentage(double percentage){
        if (percentage>=90) return "A+";
        else if(percentage>=80) return "A";
        else if(percentage>=70) return "B";
        else if(percentage>=60) return "C";
        else if(percentage>=50) return "D";
        else return "F";
    }
    public static void main(String[] args) {
        System.out.println("Single subject grade: " + calculateGrade(85));
        System.out.println("Three subjects grade: " + calculateGrade(70, 80, 90));
        System.out.println("Percentage grade: " + calculateGrade(76.5));
    }

}
