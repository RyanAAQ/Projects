package ConvertBase;

public class BaseConverter {

     public static int convert(int number, int currentBase, int convertedBase) {
         if (currentBase < 2 || currentBase > 10 || convertedBase < 2 || convertedBase > 10) {
             throw new IllegalArgumentException("Bases must be between 2 and 10");
         }
         return 0;
     }
}