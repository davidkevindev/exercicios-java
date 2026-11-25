package exercicio02;

public non-sealed class AmericanClock extends Clock {

    @Override
    public void setTime(Clock clock){
        int hour = clock.getHour();

        if(hour > 12) {
            hour -= 12;
        }

        if(hour == 0){
            hour = 12;
        }

        setHour(hour);
        setMinute(clock.getMinute());
        setSecond(clock.getSecond());
    }
}
