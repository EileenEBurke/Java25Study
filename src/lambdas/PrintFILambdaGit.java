package lambdas;

import functionalInterfaces.PrintFI;

public class PrintFILambdaGit {
    public static void main() {
        PrintFI lambdaGit = () -> {
          System.out.println("Lambda File added to GIT.");
        };
        lambdaGit.print();
    }
}
