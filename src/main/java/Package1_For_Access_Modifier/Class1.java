package Package1_For_Access_Modifier;

public class Class1 {
    public String publicString = "Public String";
    public static String public_static_string = "Static String";
    String defaultString = "Default String";
    private String privateString = "Private String";
    protected String protectedString = "Protected String";

    public void getterMethod(){
        System.out.println("Executing Class1.getterMethod()");
        //Able to access static variable within a class, by just name
        System.out.println(public_static_string);
        //Able to access public, private, protected variables by creating an object of the class within a class
        Class1 cs2 = new Class1();
        System.out.println(cs2.publicString);
        System.out.println(cs2.protectedString);
        System.out.println(cs2.privateString);
        System.out.println(cs2.defaultString);
    }

    public static void main(String[] args) {
        Class1 cs1 = new Class1();
        cs1.getterMethod();

        System.out.println("\nCalling Class2.class2Method():");
        Class2 cs2 = new Class2();
        cs2.class2Method();

        System.out.println("\nCalling Class3.class3Method():");
        Package2_For_Access_Modifier.Class3 cs3 = new Package2_For_Access_Modifier.Class3();
        cs3.class3Method();

        System.out.println("\nCalling Class4.class4Method():");
        Package2_For_Access_Modifier.Class4 cs4 = new Package2_For_Access_Modifier.Class4();
        cs4.class4Method();
    }
}
