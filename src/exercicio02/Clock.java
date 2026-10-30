package exercicio02;

public sealed class Clock permits AmericanClock, BrazilianClock {
    protected int hour;
    protected int minute;
    protected int second;

    public int getHour() {
        return hour;
    }

    public void setHour(int hour) {
        this.hour = hour;
    }

    public int getMinute() {
        return minute;
    }

    public void setMinute(int minute) {
        this.minute = minute;
    }

    public int getSecond() {
        return second;
    }

    public void setSecond(int second) {
        this.second = second;
    }

    public void clockTime(String clockType, int hour, int minute, int second){
        AmericanClock americanClock = new AmericanClock();
        BrazilianClock brazilianClock = new BrazilianClock();

        if(clockType.equalsIgnoreCase("American")){
            americanClock.setHour(hour);
            americanClock.setMinute(minute);
            americanClock.setSecond(second);
            americanClock.AmericanClock();
        }else if(clockType.equalsIgnoreCase("Brazilian")){
            brazilianClock.setHour(hour);
            brazilianClock.setMinute(minute);
            brazilianClock.setSecond(second);
            brazilianClock.BrazilianClock();
        }else{
            System.out.println("Invalid value");
        }
    }
}
