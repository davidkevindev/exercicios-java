package exercicio02;

public non-sealed class AmericanClock extends Clock {
    public void AmericanClock(){

        if(hour < 24 || minute < 60 || second < 60){
            if(hour > 12){
                hour -= 12;
                System.out.printf("%d:%d:%d", hour, minute, second);
            }else {
                System.out.printf("%d:%d:%d", hour, minute, second);
            }
        }else{
            System.out.println("Invalid value");
        }
    }

}
