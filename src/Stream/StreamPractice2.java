package Stream;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamPractice2 {

    public static void main(String[] args) {
        //practiceMapMethod();
        //practiceMapToObjMethod();
        //practiceFlatmapMethod();
        //practiceMethodFilter();
        //practiceDistinct();
        practiceSortedMethod();
    }


    //ChatGpt -> page - Exception handling
    //IMP:-
    /*
        ## Primitive Stream -
        IntStream, LongStream, DoubleStream are primitive stream in Java
        that are designed to work with primitive data types(int, long, double)

        ## Wrapper Class Stream -
        Wrapper class Stream is regular Stream that contains object of wrapper
        classes (Integer, Long, Double, etc) rather than primitive values
        Stream<Integer>, Stream<Long>, Stream<Double>

        --------
        int[] arr = {1,2,4,5,6,7};
        -> Arrays.stream(arr)   -> IntStream
        -> IntStream.of(1,2,3)  -> IntStream
        --------
        --------
        Arrays.asList(1,2,3).stream   -> Stream<Integer>
        List<Integer> list = new ArrayList<>();
        list.stream -> Stream<Integer>
        Stream.of(1,2,3)
        --------

        --------
        Primitive Streams are specialized implementation of Stream designed to handle
        primitive types directly
        |Primitive Stream   | Works with |
        - IntStream            int
        - LongStream           long
        - DoubleStream         double


        ## Methods -
        - sum()      -> IMP: only present in primitive type Stream
        - average()  -> IMP: only present in primitive type Stream
        - max()
        - min()
        - mapToObj() -> Use to convert Primitive Stream to Wrapper Stream<>

        IMP: - So to use sum() and average() on Wrapper Stream
        we first have to convert Wrapper Stream<> to Primitive Stream using mapToInt, mapToLong etc
        then use sum() and average()
        --------------

        --------------
        ## When to use which

        1] Primitive Streams [IntStream, LongStream, DoubleStream] ->
         - Working with numeric data
         - Performing aggregate operation like sum() or average()

        2] Wrapper class [Stream<Integer>, Stream<Long>, Stream<Double>] ->
        - You need a stream of object (eg: collections, serialization)
        - You are working with non-primitive data type
        --------------
     */
    public static void practiceMapToObjMethod() {

        //------------------------
        //Primitive Stream to Wrapper class Stream -

        int[] arr = {1,2,3,4,5};
        //IntStream ->    R  mapToObj(int) -> Take "int" as param and return any type

        //IntStream to Stream<Integer>
        //1] mapToObj
        Stream<Integer> integerStream = Arrays.stream(arr).mapToObj(Integer::valueOf);
        //2] boxed
        Stream<Integer> boxedStream = Arrays.stream(arr).boxed();

        //IntStream to Stream<Character>
        Stream<Character> charStream = Arrays.stream(arr).mapToObj(c -> (char)c);
        //IntStream ->    R  mapToObj(int) -> Take "int" as param and return any type
        //Can't use mapToObj(Character::valueOf) as valueOf take char not int

        //DoubleStream to Stream<Double>
        //DoubleStream ->    R  mapToObj(double) -> Take "double" as param and return any type
        double[] arr1 = {1.1, 1.2, 1.3};
        Stream<Double> doubleStream = Arrays.stream(arr1).mapToObj(Double::valueOf);
        Stream<Double> doubleStream2 = Arrays.stream(arr1).boxed();
        //---------------------------

        //---------------------------
        //Wrapper class Stream to Primitive Stream -
        // mapToInt(), mapToLong(), mapToDouble()
        List<Integer> list = Arrays.asList(1,2,3,4);
        IntStream priIntStream = list.stream().mapToInt(Integer::intValue);

        DoubleStream priDoubleStream = Stream.of(1.1,1.2,1.3).mapToDouble(Double::doubleValue);
        //--------------------------

        //Use sum()
        //Primitive Stream -
        int sum = IntStream.of(1,2,3,4).sum();
        //Wrapper Stream -
        int sum2 = Stream.of(1,2,3,4).mapToInt(Integer::intValue).sum();

    }

    //map()

    /**
     * Take Function as param -> take 1 arg and return 1 val
     */
    public static void practiceMapMethod() {
        //1: Transform Element
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        names.stream().map(String::length).forEach(System.out::println);
        names.stream().map(String::toUpperCase).forEach(System.out::println);
        names.stream().map(String::chars).forEach(System.out::println);
        //Return
        /*                                                  Internal
        java.util.stream.IntPipeline$Head@7cc355be  ----->   (65, 108, 105, 99, 101)
        java.util.stream.IntPipeline$Head@6e8cf4c6  ----->   (66, 111, 98)
        java.util.stream.IntPipeline$Head@12edcd21  ------>  (67, 104, 97, 114, 108, 105, 101)
         */
        // name.chars() -> returns IntStream of int [primitive type] zero-extending the char
        //Alice -> IntStream of int number (65, 108, 105, 99, 101) presenting char of A,l,i,c,e
        //Bob -> IntStream of int number (66, 111, 98) presenting char of B,o,b
        //Charlie -> IntStream of int number (67, 104, 97, 114, 108, 105, 101) presenting char of C,h,a,r,l,i,e

        List<IntStream> list = names.stream().map(String::chars).toList();
        // returns IntStream
        //If we try to collect(Collectors.toList()) -> it will give error as first we have to convert it to Stream<>
        int[] arr = list.get(1).toArray(); // -> //java.util.stream.IntPipeline$Head@6e8cf4c6  ----->   (66, 111, 98)

        //As it is of int[Primitive] type Stream not Integer[Wrapper] type Stream
        //name.chars() return IntStream so we can also use any stream method on it
        //So we have used mapToObj to convert each int value to Integer value

        //name.chars().mapToObj(c->c)
        //name.chars() -> Return int type Stream
        //Here we are using mapToObj method -> it will iterate over whole stream
        // and covert all primitive type to object type
        /*
        List<Stream<Integer>> list1 = names.stream().map(name -> name.chars().mapToObj(c->c)).toList();
        List<Integer> listInteger = list1.get(1).collect(Collectors.toList());

        //As we working with Integer type we can use boxed() instead of mapToObj(c->c)
        List<Stream<Integer>> listBoxed = names.stream().map(name -> name.chars().boxed()).toList();
        List<Integer> listInteger2 = list1.get(1).collect(Collectors.toList());

        //Instead of integer if we want Character type then mapToObj(c->(char)c)
        List<Stream<Character>> listChar = names.stream().map(name -> name.chars().mapToObj(c->(char)c)).toList();


        names.stream().map(name -> name.chars().mapToObj(c->c)).forEach(System.out::println);
        //Result :-
//        java.util.stream.IntPipeline$1@4edde6e5
//        java.util.stream.IntPipeline$1@70177ecd
//        java.util.stream.IntPipeline$1@1e80bfe8
        */
        //IMP -  to understand chars()
        "Manish".chars().forEach(c -> System.out.print(c + ", "));
        //It's giving reference instead of value
        //So to print the value inside stream we have to integrate over each stream and print value
        names.stream().
                map(name -> name.chars().mapToObj(c -> c)).
                forEach(stream -> stream.forEach(c -> System.out.println(c)));

        //Or Instead use flatMap()
        /*
        map()
         java.util.stream.IntPipeline$Head@7cc355be  ----->  (65, 108, 105, 99, 101)
        java.util.stream.IntPipeline$Head@6e8cf4c6  ----->   (66, 111, 98)
        java.util.stream.IntPipeline$Head@12edcd21  ------>  (67, 104, 97, 114, 108, 105, 101)

        flatMap()
        java.util.stream.IntPipeline -> (65, 108, 105, 99, 101, 66, 111, 98, 67, 104, 97, 114, 108, 105, 101
         */
        names.stream().
                flatMap(name -> name.chars().mapToObj(c -> c)).
                forEach(System.out::println);

        //Primitve Array to List
        int[] intArrayPrimitive = {1, 2, 4, 5, 6, 7};
        //Arrays.stream(intArrayPrimitive).mapToObj(c->c).collect(Collectors.toList());
        Arrays.stream(intArrayPrimitive).boxed().collect(Collectors.toList());

        Integer[] intArrayWrapper = {1, 2, 4, 5, 6, 7};
        //No need to boxed for wrapper class array
        Arrays.stream(intArrayWrapper).collect(Collectors.toList());


        //2: Convert Type
        List<String> listString = Arrays.asList("11", "22", "33");
        List<Integer> listInt = listString.stream().map(Integer::parseInt).collect(Collectors.toList());

        //3: Apply Custom Function
        Arrays.stream(intArrayPrimitive).map(c -> c * c).forEach(System.out::println);

        class Person {
            String name;
            int age;

            Person(String name, int age) {
                this.name = name;
                this.age = age;
            }
        }

        List<Person> people = Arrays.asList(new Person("Manish", 30), new Person("Mayur", 40));
        people.stream().map(person -> person.name).forEach(System.out::println);

        //Chaining map()
        Arrays.asList("Manish", "Ramesh", "Vanita").stream()
                .map(name -> name.toUpperCase())
                .map(name -> name.substring(0, 1))
                .forEach(System.out::println);
    }

    //flatMap()
    public static void practiceFlatmapMethod() {
        //flatMap() method helps flatten nested structures and handle one to many relationship
        //Both Primitive Stream and Wrapper Stream support flatMap()

        //IMP:-  flatMap() -> 1]Transform element's into Stream 2]then merge all those Stream in single Stream

        //Useful for dealing with 1]Nested Collection, 2]Optional, 3] Lists of Lists

        //  flatMap  -> return Stream<> not IntStream or primitive String
        // To return IntStream or DoubleStream or LongStream use
        // flatMapToInt, flatMapToLong, flatMapToDouble

        //1] Flatten List of List
        List<List<String>> listList = Arrays.asList(Arrays.asList("A","B","C"),
                Arrays.asList("D","E","F"),
                Arrays.asList("G","H","I"));

        List<String> listString = listList.stream()
                .flatMap(l -> l.stream())
                .collect(Collectors.toList());
        //listList.stream() -> Convert List<List<String>> to Stream<List<String>>
        // IMP-//flatMap(l -> l.stream()) -> Convert Each List<String> to Stream and then merge them all

        //Transform and flatten String
        //IMP -  to understand chars()
        "Manish".chars().forEach(c -> System.out.print(c + ", "));

        List<String> stringList = Arrays.asList("Manish", "Nagarkar");
        //flatMap Return Stream<>  and c -> c.chars() gives IntStream
        //So below will give error
        //stringList.stream().flatMap(c -> c.chars());

        //To resolve it we have to convert it into Stream<>
        List flarList = stringList.stream().flatMap(c -> c.chars().mapToObj(c1 -> (char)c1)).collect(Collectors.toList());
        System.out.println(flarList);


        String JoinedString = stringList.stream().collect(Collectors.joining(" "));
        System.out.println(JoinedString);

        //FlatMap for primitive type

        int[][] arrOfArray = {{1,2,3},{4,5,6},{7,8,9}};
        int[] flatenArray = Arrays.stream(arrOfArray).flatMapToInt(arr -> Arrays.stream(arr)).toArray();
        System.out.println(Arrays.toString(flatenArray));
    }

    public static void practiceMethodFilter() {
        //filter(Predicate) -> Its used to filter element based on Predicate
        //It allows only element that satisfy the given condition
        //Predicate -> take 1 val and retrun boolean
        //if we send the val and it return true then it remain in stream otherwise it
        //taken out og stream

        //1] Single condition
        Stream.of(1,2,3,4,5).filter(val -> val%2==0).forEach(System.out::print);

        //2] Multiple condition
        Stream.of("AAA","BBB","CAC","QQQ").filter(val -> val.length()==3 && !val.contains("A")).forEach(System.out::print);

        //3] Combine with other operation
        Stream.of("AAAA","BBBB","CACC","QQQ").filter(val -> val.length()>3).map(String::toLowerCase).forEach(System.out::print);

        Stream.of("AAAA","BBBB","CACC","QQQ").filter(val -> !val.startsWith("A")).map(String::toLowerCase).forEach(System.out::println);
        //IMP -
        //Integer Wrapper - Store 128
        /**
         *     Predicate<Integer> predicate = val -> {
         *             Integer val1 =val;
         *             Integer sum = 0;
         *             while (val!=0) {
         *                 sum = sum * 10 + (val % 10);
         *                 val = val / 10;
         *             }
         *             return val1==sum;
         *         };
         */
        //Palindrome
        Predicate<Integer> predicate = val -> {
            int val1 =val;
            int sum = 0;
            while (val!=0) {
                sum = sum * 10 + (val % 10);
                val = val / 10;
            }
            return val1==sum;
        };

        Stream.of(111,121,3111,4111,515).filter(predicate).forEach(System.out::println);

        String s = "aaabaaa";
        int start=0;
        int end =s.length()-1;
        boolean flag = true;
        while(start<=end && flag)
        {
            if(s.charAt(start)!=s.charAt(end)){
                flag = false;
                break;
            }
            start++;
            end--;
        }

        if(flag == false)
            System.out.println("Not palindrome");

        else
            System.out.println("Palindrome");
    }

    public static void practiceDistinct() {
        //distinct() -> removes method in java stream removes duplicate elements based on the elements natural equality[equal() and hashcode() implementation]

        Stream.of(1,1,2,2,3,3,4,4).distinct().forEach(System.out::print);
        //Check equality based on equal and hashcode method
        Stream.of("M","m","A","a","a","A").distinct().forEach(System.out::print);

        class Person {
            String name;
            int age;

            public Person(String name, int age) {
                this.name = name;
                this.age = age;
            }

            @Override
            public boolean equals(Object obj) {
                Person person = (Person) obj;
                return name.equals(person.name) && age == person.age;
            }

            @Override
            public int hashCode() {
                return name.hashCode() + age;
            }

            @Override
            public String toString() {
                return name + " " + age;

            }
        }
        //If we skip hashCode() implementation it will not work
        Stream.of(new Person("Manish",23),new Person("Manish",23),new Person("Mayur",23),new Person("Manish",23)).distinct().forEach(System.out::print);

        //Primitive type
        int arr[] = {11,33,2,4,11,2,33,4,5,7,3,5,67,31,3,4,5,67,7,8,42,42,5,67,78};
        //Stream way time O(n) space O(n)
        int[] arr1 = Arrays.stream(arr).distinct().toArray();
    }

    //sorted()
    public static void practiceSortedMethod() {
        //IMP - Learn Comparator First

        //If we just want to sort Collection or Array and there is no intermediate task that we had to perform
        //Then just use below way

        //If we just want to sort the Collection
        //List ->
        List<Integer> list = Arrays.asList(1,5,2,56,7,3,2,5,78,28);
        //list.sort(Comparator.naturalOrder());
        //Collections.sort(list, Comparator.reverseOrder()); //-> Natural order
        System.out.println(list);

        //Set ->
        //TreeSet store value in sorted order
        TreeSet<Integer> set = new TreeSet<>(list);
        System.out.println(set);

        //Array ->
        int [] arr = {1,5,2,56,7,3,2,5,78,28};
         /*
        Comparator only work on Object type not primitive type
         */
        //Array of int type
        int[] sample = {2,53,1,35,6,4,6,7543,64,3,567,7};
        //Arrays.sort(sample, Comparator.naturalOrder()); // -> we can't use Comparator as it require Object type
        //Same if we create a Integer Array we can use Comparator
        Arrays.sort(arr); //Only sort in natural order

        //Here we can use stream
        Arrays.stream(arr).sorted().forEach(System.out::println); // -> IntStream we can only sort in natural order
        //To sort array using comparator first we have to convert IntStream to Stream
        int[] result = Arrays.stream(arr)
                .boxed().                                           //-> Convert IntStream to Stream
                        sorted(Comparator.reverseOrder())                   //-> Sort in reverse using Comparator
                .mapToInt(Integer::intValue)                        //-> Convert Stream to IntStream for int[]
                .toArray();
    }

}
