public class Triangle extends GeometricObject {
    private double side1 = 3;
    private double side2 = 4;
    private double side3 = 5;
public Triangle(){}
public Triangle(double s1,double s2,double s3)
    throws IllegalSideException{
        if(s1<=0||s2<=0||s3<=0)
        throw new IllegalSideException(s1,s2,s3);
    this.side1 = s1;
    this.side2 = s2;
    this.side3 = s3;
}//？
public double getSide1(){return side1;}
public double getSide2(){return side2;}
public double getSide3(){return side3;}

public double getArea(){
    double bc = (side1+side2+side3)/2;
    return Math.sqrt(bc*(bc-side1)*(bc-side2)*(bc-side3));
}//面积

public double getPerimeter(){
    return side1+side2+side3;
}//周长

@Override
    public String toString() {
        return "Triangle: side1 = " + side1 +", side2 = " + side2 +", side3 = " + side3;
    }//重写toString
}
