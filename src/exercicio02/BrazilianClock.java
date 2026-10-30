package exercicio02;

public non-sealed class BrazilianClock extends Clock {
    public void BrazilianClock(){

        if(hour < 24 || minute < 60 || second < 60){
            System.out.printf("%d:%d:%d", hour, minute, second);
        }else{
            System.out.println("Invalid value");
        }
    }
}
