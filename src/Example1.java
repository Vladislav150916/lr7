
public class Example1 {
    public static void main(String[] args) {
        FirstSuperClass superObject = new FirstSuperClass("Hello");
        System.out.println(superObject.toString());

        FirstSubclass subObject = new FirstSubclass("Hi");
        System.out.println(subObject.toString());
        FirstSubclass subObjectTwo = new FirstSubclass("Bye", "Goodbye");
        System.out.println(subObjectTwo.toString());
    }
}

class FirstSuperClass {
    private String str;

    FirstSuperClass(String str){
        this.str = str;
    }
    @Override
    public String toString(){
        String result = this.getClass().getSimpleName() + "\nStr: " + str;
        return result;
    }
    public String getStr(){
        return str;
    }
}

class FirstSubclass extends FirstSuperClass {
    private String text;

    FirstSubclass(String str){
        super(str);
    }
    FirstSubclass(String str, String text){
        super(str);
        this.text = text;
    }
    @Override
    public String toString(){
        String result = this.getClass().getSimpleName() + "\nStr: " + super.getStr() + "\nText: " + text;
        return result;
    }
}