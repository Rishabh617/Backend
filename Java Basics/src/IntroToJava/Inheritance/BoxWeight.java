package IntroToJava.Inheritance;

public class BoxWeight extends Box {
    double weight;

    BoxWeight(){
        super();
        weight = 1.0;
    }
    BoxWeight(double weight) {
        this.weight = weight;
    }
    BoxWeight(double weight, double height) {
        super(height);
        this.weight = weight;
    }
    BoxWeight(double weight, double height, double length) {
        super(height, length);
        this.weight = weight;
    }
    BoxWeight(double weight, double height, double length, double width) {
        super(height, length, width);
        this.weight = weight;

    }
    BoxWeight(BoxWeight bw, double weight) {
        super(bw);
        this.weight = weight;
    }
    BoxWeight(Box box){
        super(box);
    }
    BoxWeight(Box box,double weight){
        super(box);
        this.weight = weight;
    }

}