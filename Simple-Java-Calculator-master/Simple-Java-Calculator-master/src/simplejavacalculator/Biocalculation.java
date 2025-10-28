package simplejavacalculator;

public  abstract class Biocalculation {
    public abstract double calcu(double num1,double num2);
}


class add extends Biocalculation{


    @Override
    public double calcu(double num1,double num2) {
        return num1+num2;
    }
}
class minus extends Biocalculation{


    @Override
    public double calcu(double num1,double num2) {
        return num1-num2;
    }
}
class multiply extends Biocalculation{


    @Override
    public double calcu(double num1,double num2) {
        return num1*num2;
    }
}
class divide extends Biocalculation{


    @Override
    public double calcu(double num1,double num2) {
        return num1/num2;
    }
}