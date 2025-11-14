public class ArrayCheck {
    private int[] intArray = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

    public void check(){
        for (int i = 0; i < intArray.length; i++){
            if (intArray[i] % 2 == 0){
                System.out.print(intArray[i] + " ");
            }
        }
        System.out.println();
    }
}
