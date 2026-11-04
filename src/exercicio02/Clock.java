package exercicio02;

public abstract sealed class Clock permits AmericanClock, BrazilianClock {
    protected int hour;
    protected int minute;
    protected int second;

    public int getHour() {
        return hour;
    }

    public void setHour(int hour) {
        if(hour >= 0 && hour <= 23){
            this.hour = hour;
        }else{
            System.out.println("Invalid hour! Expected a value from 0 to 23.");
        }
    }

    public int getMinute() {
        return minute;
    }

    public void setMinute(int minute) {
        if(minute >= 0 && minute < 60){
            this.minute = minute;
        }else{
            System.out.println("Invalid minute! Expected a value from 0 to 59.");
        }
    }

    public int getSecond() {
        return second;
    }

    public void setSecond(int second) {
        if(second >= 0 && second < 60) {
            this.second = second;
        }else{
            System.out.println("Invalid second! Expected a value from 0 to 59.");
        }
    }

    public String getTime(){
        return String.format("%02d:%02d:%02d", hour, minute, second);
    };

    public abstract void setTime(Clock clock);
}