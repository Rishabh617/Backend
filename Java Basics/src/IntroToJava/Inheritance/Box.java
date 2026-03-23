package IntroToJava.Inheritance;

public class Box{
    double b;
    private double h;
    double l;

    Box(){

        b=0.0;
        h=0.0;
        l=0.0;
    }
    Box(double b,double h,double l){
        this.b=b;
        this.h=h;
        this.l=l;
    }
    Box(double b,double h){
        this.b=b;
        this.h=h;

    }
    Box(double b){
        this.b=b;
    }
    Box(Box box){
        this.b=box.b;
        this.h=box.h;
        this.l=box.l;

    }
}