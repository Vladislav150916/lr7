
public class Example2 {
    public static void main(String[] args) {
        SecondSuperClass superObject = new SecondSuperClass("Hello");
        System.out.println("String: " + superObject.getStr() + "\nString length: " + superObject.getLength());

        //Проверка каждого варианта перегруженного метода
        SecondSubclass subObject = new SecondSubclass(123, "Text");
        System.out.println("String: " + subObject.getStr() + "\nValue: " + subObject.value);
        subObject.setVariable();
        System.out.println("String: " + subObject.getStr() + "\nValue: " + subObject.value);
        subObject.setVariable(100);
        System.out.println("String: " + subObject.getStr() + "\nValue: " + subObject.value);
        subObject.setVariable("Bye");
        System.out.println("String: " + subObject.getStr() + "\nValue: " + subObject.value);
        subObject.setVariable("Goodbye", 5);
        System.out.println("String: " + subObject.getStr() + "\nValue: " + subObject.value);
    }
}

class SecondSuperClass {
    private String str;

    SecondSuperClass(String str){
        this.str = str;
    }
    void setVariable(String str){
        this.str = str;
    }
    int getLength(){
        return str.length();
    }
    String getStr(){
        return str;
    }
}

class SecondSubclass extends SecondSuperClass {
    public int value;

    SecondSubclass(int value, String str){
        super(str);
        this.value = value;
    }
    void setVariable(){
        super.setVariable("");
        value = 0;
    }
    @Override
    void setVariable(String str){
        super.setVariable(str);
    }
    void setVariable(int value){
        this.value = value;
    }
    void setVariable(String str, int value){
        super.setVariable(str);
        this.value = value;
    }
}