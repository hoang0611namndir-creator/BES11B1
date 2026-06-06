public abstract class Shape {
    public Shape(String name) {
        this.name = name;
    }

    private String name;

    public Shape() {

    }

    public abstract double getArea();
    public abstract double getPerimeter();
    public void displayInfo(){
        System.out.println(name);
    }

    public String getName() {
        return name;
    }
}
