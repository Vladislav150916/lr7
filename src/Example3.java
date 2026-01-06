
public class Example3 {
    public static void main(String[] args) {
        ThirdSuperClass supObject = new ThirdSuperClass(1);
        supObject.setValues(10);
        System.out.println(supObject.toString());
        ThirdSubclass subObject = new ThirdSubclass(2, 'a');
        subObject.setValues(20, 'b');
        System.out.println(subObject.toString());
        SubSubclass subSub = new SubSubclass(3, 'z', "Text");
        subSub.setValues(30, 'c', "Hello");
        System.out.println(subSub.toString());
    }
}

class ThirdSuperClass {
    int value;

    ThirdSuperClass(int value){
        this.value = value;
    }
    void setValues(int value){
        this.value = value;
    }
    @Override
    public String toString(){
        String result = this.getClass().getSimpleName() + "\nvalue: " + value;
        return result;
    }
}

class ThirdSubclass extends ThirdSuperClass {
    char ch;

    ThirdSubclass(int value, char ch){
        super(value);
        this.ch = ch;
    }
    void setValues(int value, char ch){
        this.value = value;
        this.ch = ch;
    }
    @Override
    public String toString(){
        String result = this.getClass().getSimpleName() + "\nvalue: " + value + "\nch: " + ch;
        return result;
    }
}

class SubSubclass extends ThirdSubclass {
    String str;

    SubSubclass(int value, char ch, String str){
        super(value, ch);
        this.str = str;
    }
    void setValues(int value, char ch, String str){
        this.value = value;
        this.ch = ch;
        this.str = str;
    }
    @Override
    public String toString(){
        String result = this.getClass().getSimpleName() + "\nvalue: " + value + "\nch: " + ch +"\nStr: " + str;
        return result;
    }
}
