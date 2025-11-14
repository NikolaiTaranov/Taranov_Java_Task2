public class CompareStr {
    String a;
    String b;

    CompareStr(String a, String b){
        this.a = a;
        this.b = b;
    }

    public void compare(){
        if (a.equals(b)){
            System.out.println("Строки идентичны");
        } else {
            System.out.println("Строки неидентичны");
        }
    }
}
