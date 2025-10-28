package simplejavacalculator;

public abstract class Moncalculation {

    public abstract  double calculate(double num);
}

 class square extends Moncalculation {

     @Override
     public double calculate(double num) {
         return num * num;
     }
 }


class squart extends Moncalculation {

    @Override
    public double calculate(double num) {
        return Math.sqrt(num);
    }
}
class oneDividedBy extends Moncalculation {

    @Override
    public double calculate(double num) {
        return 1 / num;
    }
}
class cos extends Moncalculation {

    @Override
    public double calculate(double num) {
        return Math.cos(Math.toRadians(num));
    }
}

class sin extends Moncalculation {

    @Override
    public double calculate(double num) {
        return Math.sin(Math.toRadians(num));

    }
}

class rate extends Moncalculation {

    @Override
    public double calculate(double num) {
        return num / 100;

    }
}































