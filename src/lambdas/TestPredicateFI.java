package lambdas;

import functionalInterfaces.PredicateCustomFI;

import java.util.function.Predicate;

public class TestPredicateFI {
    public static void main() {
        PredicateCustomFI<Integer> lambdaCustomPredicateFI = i -> {
            return i < 0;
        };
        System.out.println("-1 is negative PredicateCustomFI.isNegative(): " + lambdaCustomPredicateFI.isNegative(-1));

        Predicate<Integer> lambdaPredicate = j -> {
            return j < 0;
        };
        lambdaPredicate.test(-1);
        System.out.println("1 is negative Predicate.test(): " + lambdaPredicate.test(1));



    }
}
