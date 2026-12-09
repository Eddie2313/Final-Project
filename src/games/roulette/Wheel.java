package games.roulette;
import java.util.Random;
public class Wheel {
    private int lastNumber;
    private Random random;


    public Wheel(){
        random = new Random();

        lastNumber = 0 ;

    }

    public int spin(){
        lastNumber = random.nextInt(36) +1;
        return lastNumber;

    }
    // flashes random numbers on one line, slowing down, then lands on the real result
    public int spinWithAnimation(){
        int delay = 50;
        for (int i = 0; i < 20; i++){
            int flash = random.nextInt(36) + 1;
            System.out.print("\rWheel is spinning... " + flash + "   ");
            try {
                Thread.sleep(delay);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            delay += 15;
        }
        spin();
        System.out.println("\rWheel is spinning... " + lastNumber + "   ");
        return lastNumber;
    }

    public int getLastNumber(){
        return lastNumber;
    }
    //odd numbers are red, even numbers are black
    public static boolean isRed(int number){
        if (number % 2 == 1){
            return true;
        }
        else{
            return false;
        }
    }
    public static boolean isBlack(int number){
        if (number % 2 == 0){
            return true;
        }
        else{
            return false;
        }
    }

    public static String colorOf(int number){
        if (isRed(number)){
            return "RED";

        }
        return "BLACK";
    }

}
