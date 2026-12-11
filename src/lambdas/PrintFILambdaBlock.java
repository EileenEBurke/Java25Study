package lambdas;

import functionalInterfaces.PrintFI;

public class PrintFILambdaBlock {

    public static void main() {
        PrintFI printFILambdaBlock = () -> {
            System.out.println("Lambda Code Block of PrintFI");
        };
        printFILambdaBlock.print();
    }
}
