import java.util.function.Function;
import java.util.function.Supplier;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static <Fonction> void main(String[] args) {

        //First implementation
        ValueZeroParam v1 = () -> 12.5;
        ValueOneParam w1 = name -> name+" is the guilty";
        ValueManyParam z1 = (first, second) -> first %2 == second;

        System.out.println(v1.getValue());
        System.out.println(w1.getReason("Makassi"));
        System.out.println(z1.areEquivalent(4,0));

        // Second implementation
        ValueZeroParam v2 = new ValueZeroParam() {
            @Override
            public double getValue() {
                return 20.4;
            }
        };
        ValueOneParam w2 = new ValueOneParam() {
            @Override
            public String getReason(String delay){
                return delay+" is the reason";
            }
        };
        ValueManyParam z2 = new ValueManyParam() {
            @Override
            public boolean areEquivalent(double first, double second){
                return first % 2 == second;
            }
        };
        System.out.println(v2.getValue());
        System.out.println(w2.getReason("Lonelyness"));
        System.out.println(z2.areEquivalent(6,3));

    }
}