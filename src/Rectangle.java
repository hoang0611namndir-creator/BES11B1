public class Rectangle extends Shape implements Drawable {
    private double width;
    private double height;

    public Rectangle(double width, double height,String name) {
        super(name);
        this.width = width;
        this.height = height;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println(getArea());
        System.out.println(getPerimeter());
        draw();
    }

    @Override
    public void draw() {
        System.out.println("[]");
    }

    @Override
    public double getArea() {
        return width*height;
    }

    @Override
    public double getPerimeter() {
        return 2*(width+height);
    }
}
