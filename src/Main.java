//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle(10.2,10.5, "rectangle");
        Circle circle = new Circle("circle", 10);
        Shape[] ar = {circle,rectangle};
        for (Shape s : ar){
            s.displayInfo();
        }

    }
}