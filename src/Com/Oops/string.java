package Com.Oops;
class ch{
    void index(){
        //method returns the character at the specified index in a string.
            String name = "kajal manjhi";
            char n =name.charAt(7);
            System.out.println(n);
    }
    void in(){
        String name = "kajal manjhi";
        int n =name.codePointAt(0);
        System.out.println(n);
    }

}
public class string {
    public static void main(String[] args) {
       ch c=new ch();
      // c.index();
       c.in();
    }
}
