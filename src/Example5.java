
public class Example5 {
    public static void main(String[] args) {
        FifthSuperClass sup = new FifthSuperClass("Hello");
        sup.printValues();
        FifthSubclass sub = new FifthSubclass("Text", 123);
        sub.printValues();
        SixthSubclass subTwo = new SixthSubclass("Text2", 'a');
        subTwo.printValues();
        FifthSuperClass polymorph = new FifthSubclass("Goodbye", 555);
        polymorph.printValues();
    }
}

class FifthSuperClass {
    private String str;

    FifthSuperClass(String str){
        this.str = str;
    }
    void printValues(){
        System.out.println(this.getClass().getSimpleName() + "\nStr: " + str);
    }
    String getStr(){
        return str;
    }
}

class FifthSubclass extends FifthSuperClass {
    private int value;

    FifthSubclass(String str, int value){
        super(str);
        this.value = value;
    }
    @Override
    void printValues(){
        System.out.println(this.getClass().getSimpleName() + "\nStr: " + this.getStr() + "\nValue: " + value);
    }
}

class SixthSubclass extends FifthSuperClass {
    private char ch;

    SixthSubclass(String str, char ch){
        super(str);
        this.ch = ch;
    }
    @Override
    void printValues(){
        System.out.println(this.getClass().getSimpleName() + "\nStr: " + this.getStr() + "\nChar: " + ch);
    }
}