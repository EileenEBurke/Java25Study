package lambdas;

import functionalInterfaces.PrintFI;

public class PrintFILambdasAll {
    public static void main() {
        // Pre Java 8
        PrintFI printFIPre8 = new PrintFI() {
            @Override
            public void print() {
                System.out.println("Pre Java 8 FI execution");
            }
        };
        printFIPre8.print();

        PrintFI printFI = () -> {
            System.out.println("Inside LambdaInAction Block");
        };

        PrintFI printFIStatement = () -> System.out.println("Inside LambdaInAction Statement");

        printFI.print();
        printFIStatement.print();
    }
}
