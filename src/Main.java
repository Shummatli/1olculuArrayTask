import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] numbers = new int[5];

        System.out.println("Zehmet olmasa 5 dene tam eded daxil edin");

        for (int i = 0; i < numbers.length; i++) {
            System.out.print((i+1) + ". eded");
            numbers[i]=scanner.nextInt();


        }

        System.out.println("Daxil edilen ededler");
        for (int num : numbers){
            System.out.println(num + " ");

        }

        System.out.println();

        int sum = 0;
        for (int num : numbers){
            sum+=num;
        }


        double averageStream = Arrays.stream(numbers).average().orElse(0);


        System.out.println("cem" + sum);
        System.out.println("ortalama" + averageStream);


        int min = Arrays.stream(numbers).min().orElse(Integer.MIN_VALUE);
        int max = Arrays.stream(numbers).min().orElse(Integer.MAX_VALUE);

        System.out.println("min" + min);
        System.out.println("max" + max);





    }
}