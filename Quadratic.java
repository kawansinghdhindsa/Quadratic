import java.util.Scanner;
public class Quadratic {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.printf("What is A: ");
        double A = input.nextDouble();
        System.out.printf("What is B: ");
        double B = input.nextDouble();
        System.out.printf("What is C: ");
        double C = input.nextDouble();
        double X = (-B+Math.sqrt(Math.pow(B, 2)-4*A*C))/(2*A);
        double Y = (-B-Math.sqrt(Math.pow(B, 2)-4*A*C))/(2*A);
        double G =  (-B+Math.sqrt(Math.pow(B, 2)-4*A*C));
        double H = (2*A);
        double I =  (-B-Math.sqrt(Math.pow(B, 2)-4*A*C));
        double S = -X;
        double T = -Y;
        System.out.printf("X=%.2f%n",X);
        System.out.printf("X=%.2f%n",Y);
        System.out.printf("%.2f/%.2f = %.2f%n",G,H,G/H);
        System.out.printf("%.2f/%.2f = %.2f%n",I,H,I/H);
        //String j = "+";
        if (S>=0 && T>=0){
            System.out.printf("(X+%.2f)(x+%.2f)",S,T);
        }else if (S<0 && T>=0){
            System.out.printf("(X%.2f)(x+%.2f)",S,T);
        }else if (S>=0 && T<0){
            System.out.printf("(X+%.2f)(x%.2f)",S,T);
        }else if (S<0 && T<0){
            System.out.printf("(X%.2f)(x%.2f)",S,T);
        }
    }
}
