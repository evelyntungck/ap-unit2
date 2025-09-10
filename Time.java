public class Time {
    public static void main (String [] args) {
    int hour = 19;
    int minute = 42;
    int second = 30;
    double secondsperDay = 86400.0;
    double timeSinceMidnight = 70950.0;
    System.out.println ("Number of seconds since midnight: " + (hour*3600 + minute*60 + second));
    System.out.println ("Number of seconds remaining: " + (secondsperDay - (hour*3600 + minute*60 + second)));
    
    System.out.println ("Percentage of time remaining: " + (timeSinceMidnight/secondsperDay)*100);
    
    int hour2 = 20;
    int minute2 = 10;
    int second2 = 15;
    double timeSinceMidnight2 = 72615.0;
    System.out.println ("Time elapsed since start: " + ((hour2*3600 + minute2*60 + second2)-timeSinceMidnight));
    
}

}