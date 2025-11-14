public class IntOprions {
    private int a;
    private int b;
    private int i;

    IntOprions(int a, int b, int i){
        this.a = a;
        this.b = b;
        this.i = i;
    }

    public void comparator(){
        if (a > b) System.out.println("a > b");
        else if (a < b) System.out.println("a < b");
        else System.out.println("a = b");
    }

    public void calculator(){
        switch (i){
            case 2:
                System.out.println("a + b = " + (a + b));
                break;
            case 3:
                System.out.println("a - b = " + (a - b));
                break;
            case 4:
                if (b == 0){
                    System.out.println("Нельзя делить на ноль. Попробуйте ввести другие числа.");
                    break;
                } else {
                    System.out.println("a / b = " + (a / b));
                    break;
                }
            case 5:
                System.out.println("a * b = " + (a * b));
                break;
        }
    }
}
