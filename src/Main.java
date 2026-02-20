import java.util.Arrays;
import java.util.Collections;
import java.util.List;


public class Main {
            public static void main(String []args){
                List<Integer> numbers = Arrays.asList(1,2 ,13,18,20,4);
                System.out.println("Original List:"+numbers);
                System.out.println("Even numbers:"+EvenNumberFilter.filterEvenNumber(numbers));

                List<Integer> empty = Collections.emptyList();
                System.out.println("\noriginal emptylist:"+empty);
                System.out.println("filtered list:"+EvenNumberFilter.filterEvenNumber(empty));

                List<Integer>odd = Arrays.asList(1,3,5,7,11,13);
                System.out.println("\noriginal odd list :"+odd);
                System.out.println("even number filtered list:"+EvenNumberFilter.filterEvenNumber(odd));
            }}

