public class IllegalSideException extends Exception {
    private double side1,side2,side3;
    public IllegalSideException(){
        super("Illegal Sides");
    }

public IllegalSideException(double s1,double s2,double s3){
    super("Illegal Sides"+s1+" "+s2+" "+s3);
    this.side1 = s1;
    this.side2 = s2;
    this.side3 = s3;
}

@Override
public String getMessage(){
    return "Illegal Sides: " + side1 + ", " + side2 + ", " + side3;
}
}//继承Exception进行无效边界判断
