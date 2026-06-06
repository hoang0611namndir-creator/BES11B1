public class Circle extends Shape implements Drawable{
    private double radius;

    public Circle(String name, double radius) {
        super(name);
        this.radius = radius;
    }

    @Override
    public void draw() {
        System.out.println("o");
    }

    @Override
    public double getArea() {
        return radius*radius*3.14;
    }

    @Override
    public double getPerimeter() {
        return radius*2*3.14;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println(getArea());
        System.out.println(getPerimeter());
        draw();
    }
}
