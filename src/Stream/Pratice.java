package Stream;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Pratice {

    public static void main(String[] args) {
        Stream.of(1,1,1,2,2,3,73,4,5,6,44).distinct().sorted(Comparator.reverseOrder()).limit(2).forEach(System.out::println);

        String name = Stream.of("Mnidh", "fahjkaf", "afaf").max(Comparator.comparing(s->s.length())).orElse(null);

        System.out.println(name);

        String out = Stream.of("aa","aa","rwrw","wr","te","wr").collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream().max(Comparator.comparing(map -> map.getValue())).orElse(null).getKey();

        System.out.println(out);

        List<Integer> numbers = Arrays.asList(1, 10, 15, 23, 41, 121, 19, 5, 11);

        List<Integer> result = numbers.stream()
                .map(String::valueOf)          // convert number to String
                .filter(n -> n.startsWith("1")) // keep only those starting with 1
                .map(Integer::valueOf)          // convert back to Integer
                .collect(Collectors.toList());

        System.out.println("Numbers starting with 1: " + result);

        Stream.of(1,1,1,2,2,3,73,4,5,6,44).distinct().sorted(Comparator.reverseOrder()).skip(1).limit(1).forEach(System.out::println);

        String str = "manishmans";

        Set<Character> string = str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream().filter(s -> s.getValue() > 1).map(s -> s.getKey()).collect(Collectors.toSet());

        Character firstNonRepeating = str.chars()
                .mapToObj(c -> (char) c)
                .collect(
                        LinkedHashMap<Character,Integer>::new,
                        (m, c) -> m.put(c, m.getOrDefault(c, 0) + 1),
                        LinkedHashMap::putAll
                )
                .entrySet()
                .stream()
                .filter(e -> e.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);



        HashSet<Character> set = new HashSet<>();
        HashSet<Character> set2 = new HashSet<>();

        for (Character c : str.toCharArray()) {
            if (set.contains(c)) set2.add(c);
            set.add(c);
        }


        List<Integer> list = List.of(1,2,2,3,8,4,5,1,3,4,5,6);

        LinkedHashMap<Integer,Integer> map= new LinkedHashMap();

        for(Integer num : list) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        System.out.println(map);
        for(Map.Entry<Integer,Integer> entry : map.entrySet()) {
            System.out.println("hete");
            if (entry.getValue() == 1)
            {System.out.println("VAlue" +entry.getKey());
                break;
            }
        }


    }

}
