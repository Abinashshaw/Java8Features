package StreamAPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class IntroStream {
    //Stream is related to Collections / Group of Objects
    public static void main(String[] args) {
        List<Integer> integers = List.of(50, 2, 4, 22, 78, 64);
        System.out.println(integers);
        //integers.add(14); -- this object is immutable

        List<Integer> list = Arrays.asList(14, 15, 58, 47, 43);
        System.out.println(list);
//        list.add(74); -- This list is immutable

        List<Integer> integers1 = new ArrayList<>();
        integers1.add(67);
        integers1.add(47);
        integers1.add(14);
        integers1.add(85);

        System.out.println(integers1);

//      Find out Even Elements from the list
        List<Integer> evenNumbers = new ArrayList<>();

        for(int i : integers){
            if(i>10){
                evenNumbers.add(i);
            }
        }

        System.out.println(evenNumbers);

//        List<Integer> collect = integers.stream().filter(i -> i%2 == 0).collect(Collectors.toList());
        List<Integer> collect = integers.stream().filter(i -> i>10).toList();
        System.out.println(collect);

    }
}
