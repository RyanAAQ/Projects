public class Flip {

    public static int [] flipSumOfOdd(int [] elements){
        for(int index = 0; index < elements.length; index += 2){
                if((elements[index] + elements[index + 1]) % 2 != 0){
                    int temp = elements[index];
                    elements[index] = elements[index + 1];
                    elements[index + 1] = temp;
                }
            }
        return elements;
    }
}
