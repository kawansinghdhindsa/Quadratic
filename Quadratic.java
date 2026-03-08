import java.util.Scanner;
public class Quadratic {
    public static void main(String[] args) {
        //Asks for the values
        Scanner input = new Scanner(System.in);
        System.out.printf("What is A: ");
        double A = input.nextDouble();
        System.out.printf("What is B: ");
        double B = input.nextDouble();
        System.out.printf("What is C: ");
        double C = input.nextDouble();
        //Finds the exact x and y values
        double X = (-B+Math.sqrt(Math.pow(B, 2)-4*A*C))/(2*A);
        double Y = (-B-Math.sqrt(Math.pow(B, 2)-4*A*C))/(2*A);
        //Finds the simplified numerator and denominator
        double G =  (-B+Math.sqrt(Math.pow(B, 2)-4*A*C));
        double H = (2*A);
        double I =  (-B-Math.sqrt(Math.pow(B, 2)-4*A*C));
        //Finds the answer when equaled to 0
        double S = -X;
        double T = -Y;
        //Prints the exact x and y values
        System.out.printf("X=%.2f%n",X);
        System.out.printf("X=%.2f%n",Y);
        //Print the simplified numerator and deniminator
        System.out.printf("%.2f/%.2f = %.2f%n",G,H,G/H);
        System.out.printf("%.2f/%.2f = %.2f%n",I,H,I/H);
        //Prints the value when the equation = zero
        if (S>=0 && T>=0){
            System.out.printf("(X+%.2f)(x+%.2f)",S,T);
        }else if (S<0 && T>=0){
            System.out.printf("(X%.2f)(x+%.2f)",S,T);
        }else if (S>=0 && T<0){
            System.out.printf("(X+%.2f)(x%.2f)",S,T);
        }else if (S<0 && T<0){
            System.out.printf("(X%.2f)(x%.2f)",S,T);
        }
        //Asks, finds and then prints the unsimplified numerators and denominators
        System.out.printf("%nExpand?(Y/N)");
        String Expand = input.next();
        if (Expand.equals("Y")){
            double E = Math.pow(B, 2)-4*A*C;
            System.out.printf("%.2f +/- SQRT(%.2f)",B*-1,E);
            System.out.printf("%n");
            for (int Line=0;Line<30;Line++){
                System.out.printf("-");
            }
            System.out.printf(("%n(2*%.2f) = %.2f"),A,2*A);
        }
        input.close();
    }
}
