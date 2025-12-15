public class Time {
    int hours;
    int minutes;

    public Time(int hours, int minutes) {
        this.hours = hours;
        this.minutes = minutes;
    }

    public static Time addTime(Time t1, Time t2) {
        int totalMinutes = t1.minutes + t2.minutes;
        int totalHours = t1.hours + t2.hours + totalMinutes / 60;
        totalMinutes = totalMinutes % 60;
        return new Time(totalHours, totalMinutes);
    }

    public String toString() {
        return hours + " hours " + minutes + " minutes";
    }

    public static void main(String[] args){
        Time t1= new Time(2,55);
        Time t2= new Time(5,45);
        Time t3= addTime(t1,t2);
        System.out.println("sum :" + t3);
   }
}
