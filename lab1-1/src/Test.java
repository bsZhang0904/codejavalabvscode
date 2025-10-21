public class Test {
    public static void main(String[] args) {
        try{
            Triangle t1 = new Triangle(3,4,5);
            t1.setColor("yellow");
            t1.setFilled(true);
            System.out.println(t1.toString());
            System.out.println("Area: " + t1.getArea());
            System.out.println("Perimeter: " + t1.getPerimeter());
            System.out.println("Color: " + t1.getColor());
            System.out.println("Filled: " + t1.isFilled());
            Triangle t2 = new Triangle(-1, 0, 1);
        }catch(IllegalSideException e){
            System.out.println(e.getMessage());

        }
    }
}
