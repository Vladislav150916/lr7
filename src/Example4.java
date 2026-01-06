
public class Example4 {
    public static void main(String[] args) {
        FourthSuperClass sup = new FourthSuperClass('a');
        FourthSuperClass supCopy = new FourthSuperClass(sup);
        supCopy.printValues();
        FourthSubclass sub = new FourthSubclass('b', "Hello");
        FourthSubclass subCopy = new FourthSubclass(sub);
        subCopy.printValues();
        SecondSubSubclass subsub = new SecondSubSubclass('c', "Goodbye", 123);
        SecondSubSubclass subsubCopy = new SecondSubSubclass(subsub);
        subsubCopy.printValues();
    }
}

class FourthSuperClass {
    char ch;

    FourthSuperClass(char ch){
        this.ch = ch;
    }
    FourthSuperClass(FourthSuperClass sc){
        this.ch = sc.ch;
    }
    void printValues(){
        System.out.println("Ch: " + ch);
    }
}

class FourthSubclass extends FourthSuperClass {
    String str;

    FourthSubclass(char ch, String str){
        super(ch);
        this.str= str;
    }
    FourthSubclass(FourthSubclass sb){
        super(sb);
        this.str = sb.str;
    }
    @Override
    void printValues(){
        System.out.println("Ch: " + ch + "\nStr: " + str);
    }
}

class SecondSubSubclass extends FourthSubclass {
    int value;

    SecondSubSubclass(char ch, String str, int value){
        super(ch, str);
        this.value = value;
    }
    SecondSubSubclass(SecondSubSubclass ssb){
        super(ssb);
        this.value = ssb.value;
    }
    @Override
    void printValues(){
        System.out.println("Ch = " + ch + "\nStr = " + str + "\nValue = " + value);
    }
}
