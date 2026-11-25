package exercicio02;

public non-sealed class BrazilianClock extends Clock {

    @Override
    public void setTime(Clock clock){
        setHour(clock.getHour());
        setMinute(clock.getMinute());
        setSecond(clock.getSecond());
    }
}
