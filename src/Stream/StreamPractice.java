package Stream;

import java.util.*;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;


public class StreamPractice {
    public static void main(String[] args) {

        /**
         * Predicate<T>  ->  boolean method(T t); ->Take 1 arg and return boolean; Structure of lamda  i -> return boolean
         * Funtion<T,R>  ->  R method(T t) -> Take 1 arg and return same type or differnt type of 1 arg;  i -> return i*i
         * Consumer<T>  -> void method(T t) -> Take 1 arg retun nothing ; i -> no return;
         * Supplier<T> -> T method() -> Taking no value return 1 value;
         *
         * Funtion-
         *
         * 	Funtion<T,R>  ->  R method(T t) -> Take 1 arg and return same type or differnt type of 1 arg;  i -> return i*i
         * 	UnaryOperator<T> -> T method(T t) - >Take one arg and return same type of arg; i -> i*2
         *
         * 	Two argument->
         *
         * 	BiFuntion<T,U,R> -> R method(T t, U u)-> Take two return one value; (x,y) -> x*y
         * 	BinaryOperator<T> -> Same as BiFuntion but all three param is of same type
         * 	T method(T t1,T t2)-> (1,2) -> 1*2
         *
         *
         * BiPredicate<T,U> -> boolean method(T t, U u) -> take two arg and return boolean; (x,y) -> return boolen
         *
         *
         * BiConsumer<T,U> -> void method(T t, U u)-> take two arg return no-> (x,y) -> no return
         */
        //List
        List<Integer> l = Arrays.asList(1,2,3,4,5);
        //error in converting int[] into list<integer>

        //error in converting int[][] into list<list<integer>>
        List<List<Integer>> ll = Arrays.asList(Arrays.asList(1,2,3),Arrays.asList(4,5,6),Arrays.asList(5,6,7));

        //Getting Stream Object
        //1.
        Stream s1 = Stream.of("1,2,3,4,5,6");
        //2.
        int[] arr = {1,2,4,5,6,7};
        IntStream s2 =  Arrays.stream(arr);
        //3.
        //IMP to convert int[] to List<Integer>
        /*
        Internal Working of boxed - it apply Integer::valueOf to all value in array
         public final Stream<Integer> boxed() {
        return mapToObj(Integer::valueOf, 0);
    }
        * */
        List<Integer> list = Arrays.stream(arr).boxed().collect(Collectors.toList());
        //return List<int[]>
        Stream<Integer> s3 = list.stream();
        //4. To do

        //Intermediate Operations
        /*
        1.map(Funtion)
         */
        //map - return a stream consisting of the results of applying the given function to the elements of this stream
        //map -> param is of funtion type
        // so take 1 arg and return 1
        //i -> i*i  -> for map -> int method(int i){return i*i}
        //stream iterate through each value and apply this funtion and replace with this value
        //collect -> return the result of the intermediate operations performed on the stream.
        //based on collector passed
        List<Integer> list2 = s3.map(i->i*i).collect(Collectors.toList());
        System.out.println(list2);

        /*
        2. filter(Predicate)
         */
        //filter - select elements as per the Predicate passed as an argument.
        //take Predicate as param -> take 1 arg and return boolean
        //it iterate through stream if that param return true then only that value is selected otherwise not
        //same s3 stream cannt be used why?
        /**
         * A Stream should be operated on (invoking an intermediate or terminal stream operation) only once. A Stream implementation may throw IllegalStateException if it detects that the Stream is being reused.
         *
         * Whenever a terminal operation is called on a Stream object, the instance gets consumed and closed.
         *
         * Therefore, we’re only allowed to perform a single operation that consumes a Stream, otherwise, we’ll get an exception that states that the Stream has already been operated upon or closed.
         */
        //Run below and see -
        //s3.filter(i->i>2).forEach(System.out::println);
        Stream<Integer> s4 = list.stream();
        s4.filter(i->i>2).forEach(System.out::println);
        //s4.filter(i->i+2).collect(Collectors.toList());// -> give error as not returning boolean

        /*
        3.sorted()
         */
        //IMP - Arrays.stream(arr).sorted().boxed()
        int[] arr1 = {2,4,21,5,6,734,7,54,7,48};
        //SORT based on natural order
        List<Integer> list3 = Arrays.stream(arr1).sorted().boxed().collect(Collectors.toList());
        //using compartor //Arrays.stream(arr1) - > return INtStream
        //Comparator -> + big, - small, 0 equal
        //Comparator is a funtional interface
        //a.compareTo(b) -> if result is
        List<Integer> list4 = Arrays.stream(arr1).boxed().sorted((o1, o2) -> o2-o1).collect(Collectors.toList());
        System.out.println(list4);

        String[] str = {"qwsss","esw","aws"};
        String[] str2 = Arrays.stream(str).sorted((a, b)->b.compareTo(a)).toArray(String[]::new);
        System.out.println(Arrays.asList(str2));

        //Sort based on length
        String[] str3 = Arrays.stream(str).sorted((a,b)->a.length()-b.length()).toArray(String[]::new);
        // String[] str3 = Arrays.stream(str).sorted(Comparator.comparingInt(String::length)).toArray(String[]::new);
        System.out.println(Arrays.asList(str3));

        //For List ->  list.sort(Comparator) , Collection.sort(list,Comparator)
        //For array -> Arrays.sort(int[], from, to, comparator)

        /*
        flatMap()
         */
        int[][] arrr = {{1,23,4,5},{2,3,4}};
        List<List<Integer>> li = Arrays.stream(arrr).map(arr5->Arrays.stream(arr5).boxed().collect(Collectors.toList())).collect(Collectors.toList());
        System.out.println(li);
        //map - return -> stream obj
        //map -> do the action givien in param on each element and replace the returned value in place of it
        // for below we passed the list and perform list.stream() which return stream and map just
        //placed the return stream in plcae of list passed
        li.stream().map(list6->list6.stream()).forEach(System.out::println); //Stream -> [Stream,Stream]
        //flatmap will do the same as above but instead of just returning it will flat all the stream and
        //combine all the stream and return a single stream
        li.stream().flatMap(list6->list6.stream()).forEach(System.out::println);//Stream -> [1,23,4,5,2,3,4]

        List<String>  stringll = Arrays.asList("Hello Manish","Hi Manish","Bye Manish");
        //flatmap will only flat and join only the stream type no other type
        stringll.stream().map(l1 -> l1.split(" ")).forEach(System.out::println); //-> [String[],String[],String[]]
        // stringll.stream().flatMap(l1 -> l1.split(" ")).forEach(System.out::println);
        //IMP ->flatMap only flat and join Stream type
        stringll.stream().flatMap(l1 -> Arrays.stream(l1.split(" "))).forEach(System.out::println);//-> ["Hello", "Manish","Hi", "Manish","Bye" ,"Manish"]

        List<String>  string5= Arrays.asList("Hello Manish","Hi Manish","Bye Manish");
        System.out.println("REsult");
        string5.stream().flatMapToInt(s -> Arrays.stream(s.chars().toArray())).mapToObj(c->String.valueOf((char)c)).forEach(System.out::println);
        //Spilting char
        //for intStream need to use flatmapToInt
        //First spilt the Stream into word and merge it then
        //taken that stream and spilt it into char array which return IntStream and flat map all int into one stream
        //then usinf mapToObj chnage every int to char back
        /**
         * String class method
         * public IntStream chars() -> chars() return IntStream[int primitive type]
         */
        string5.stream().flatMap(s11->Arrays.stream(s11.split(" "))).flatMapToInt(s12->Arrays.stream(s12.chars().toArray())).mapToObj(c->String.valueOf((char)c)).forEach(System.out::println);
        /*
        we can say that if there is a Stream of List of <<Data Type>> before flattening, then on applying flatMap(), Stream of <<Data Type>> is returned after flattening.

         */

        /*
        distinct ()
         */
        //Removes duplicate elements. It returns a stream consisting of the distinct elements (according to Object.equals(Object)).
        //use Object.equals(Object) to check distinct obj
        //IMP Stream.of
        Stream.of("Manish","Manish",new String("Manish")).distinct().forEach(System.out::print);//as it use .equals() that why no issue
        //Stream.of(1,2,2,2,1).distinct().forEach(System.out::print);

        /*
        peek()
         */
        //:- As forEach is a Terminal Operations So once we use it to print then we can't use that stream again
        //So to print stream without terminating it we can use peek
        //It does not affect any value of stream
        //This method exists mainly to support debugging, where you want to see the elements as they flow past a certain point in a pipeline“.
        //it is use to just peek the reslt of the stream in the middle it does not affect any value in stream
        //Stream.of(1,2,3,4,5,6).peek(i->System.out.print(i)) //-> it will give no output as peek is intermidate method
        //Performs an action on each element without modifying the stream. It returns a stream consisting of the elements of this stream, additionally performing the provided action on each element as elements are consumed from the resulting stream.
        Stream.of(1,2,3,4,5,6).map(i->i+2).peek(i->System.out.print(i)).collect(Collectors.toList());

        Stream.of("one", "two", "three", "four")
                .filter(e -> e.length() > 3)
                .peek(e -> System.out.println("Filtered value: " + e))
                .map(String::toUpperCase)
                .peek(e -> System.out.println("Mapped value: " + e))
                .collect(Collectors.toList());

        //#############################################################################################

        /*
        Terminal Operations
         Terminal Operations are the type of Operations that return the result. These Operations are not processed further just return a final result value.
         */

        /*
        Intermediate Operations -> return Stream -> that why we pass that stream to other Intermediate operation
        Terminal Operations -> final result -> no stream
         */

        /*
        collect()
         */
        //The collect method is used to return the result of the intermediate operations performed on the stream.
        //It return the result based on the Collector passed

        //Different collectors example-
        //1. Collectors.toList  -> It return List<T>
        List<Integer> intList = Stream.of(1,2,3,4,5,6).collect(Collectors.toList());

        //2. Collectors.toSet  -> It return Set<T> ->remove duplicate
        Set<Integer> setstream = Stream.of(1,1,1,2,2,3,4,5,6,44).collect(Collectors.toSet());

        //3. Collectors.toMap -> It return Map<T,U>
        Map<String,Integer> map = Stream.of(1,2,3,4,5,6).collect(Collectors.toMap(String::valueOf, i->i));
        //We have to take care of key duplicate
        //Map<String,Integer> map = Stream.of(1,2,3,4,5,6,1).collect(Collectors.toMap(String::valueOf, i->i)); //-> duplicateKeyException
        System.out.println(map);

        //4. Collectors.joining() -> It return String
        //String sttt = Stream.of("Hi","Manish","Nagarkar").collect(Collectors.joining());//->no delimiter -> what should be added betn two string
        // as nothing is passed so all string is joined together with no space -> o/p - HiManishNagarkar
        //String sttt = Stream.of("Hi","Manish","Nagarkar").collect(Collectors.joining(" ")); //-> o/p - Hi Manish Nagarkar
        String sttt = Stream.of("Hi","Manish","Nagarkar").collect(Collectors.joining(" ","{","}"));//-> three param is passed - 1] delimiter 2] prefix -> infront of string 3] suffix -> end of string
        //o/p - {Hi Manish Nagarkar}
        System.out.println(sttt);

        //5. Collectors.count() -> It return Long
        // return number of element in stream
        // long val = Stream.of(1,1,1,2,2,3,4,5,6,44).collect(Collectors.counting());
        //easy way
        long val = Stream.of(1,1,1,2,2,3,4,5,6,44).count();
        System.out.println(val);

        //IMP -
        //6. Collectors.groupingBy() -> It return map<K , List<T>>
        //It groups element based on the Function passed[take 1 param and return 1 param]
        //It return Map<K , List<T>> where key will be -> result of the Function and
        // value will be List of element which give same value when passed through that Function
        //Here we passed the stream to Function - i -> i%2 -> if the num is even it will give ans as 0 and for odd 1
        //o/p -{0=[2, 2, 4, 6, 44], 1=[1, 1, 1, 3, 5]}
        Map<Integer, List<Integer>> map2 = Stream.of(1,1,1,2,2,3,4,5,6,44).collect(Collectors.groupingBy(i->i%2));
        System.out.println(map2);
        System.out.println("Even :-" + map2.get(0));
        System.out.println("Odd :-" + map2.get(1));

        //Find max occurance
        Optional<Map.Entry<Integer, Long>> dmeomap = Stream.of(1,1,1,2,2,3,4,5,6,44).collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream().max(Comparator.comparingLong(Map.Entry::getValue));
        dmeomap.ifPresent(entry -> System.out.println(entry.getKey() + " " + entry.getValue()));

        //Optimal way to find max as per chat gpt
        /**
         *         List<Integer> numbers = Arrays.asList(1, 2, 2, 3, 3, 3, 4, 5, 5, 5, 5);
         *
         *         // Find the number with the maximum frequency in a single pass
         *         Map<Integer, Long> frequencyMap = new HashMap<>();
         *         int mostFrequentNumber = -1;
         *         long maxCount = 0;
         *
         *         for (int num : numbers) {
         *             long count = frequencyMap.getOrDefault(num, 0L) + 1;
         *             frequencyMap.put(num, count);
         *
         *             if (count > maxCount) {
         *                 maxCount = count;
         *                 mostFrequentNumber = num;
         *             }
         *         }
         *
         *         System.out.println("Most frequent number: " + mostFrequentNumber + " with " + maxCount + " occurrences");
         *     }
         * }
         */

        //Group by first letter
        //Map<K, List<T>> -> type of K and T changes based on Stream and the function return value
        Map<Character, List<String>> map3 = Stream.of("Hi","Manish","Nagarkar","Mayur").collect(Collectors.groupingBy(s->s.charAt(0)));
        System.out.println(map3);

        //Group by length
        //Map<K, List<T>> -> type of K and T changes based on Stream and the function return value
        Map<Integer, List<String>> map4 = Stream.of("Hi","Manish","Nagarkar","Mayur").collect(Collectors.groupingBy(String::length));
        System.out.println(map4);


        //7. Collectors.partitioningBy() -> It return Map<Boolean , List<T>>
        //Its take Predicate as param[Predicate -> take one param and return boolean]
        //same as grouping but it just return two value true and false
        //Its partition the element in two group true and false
        Map<Boolean, List<Integer>> map5 = Stream.of(1,1,1,2,2,3,4,5,6,44).collect(Collectors.partitioningBy(i->i>4));
        System.out.println(map5); //-> {false=[1, 1, 1, 2, 2, 3, 4], true=[5, 6, 44]}

        Map<Boolean, List<String>> map6 = Stream.of("Hi","Manish","Nagarkar","Mayur").collect(Collectors.partitioningBy(s->s.length()>6));
        System.out.println(map6); // {false=[Hi, Manish, Mayur], true=[Nagarkar]}

        //8. Collectors.summingInt() -> return Integer , Collectors.summingLong()-> return Long, Collectors.summingDouble() -> return Double
        //it sum the whole stream list and return the o/p
        Integer a = Stream.of(1,1,1,2,2,3,4,5,6,44).collect(Collectors.summingInt(s->s));
        //Instead of above if we have IntStream or DoubleStream or LongStream
        //Stream.of(1,1,1,2,2,3,4,5,6,44) this does not return IntStream so can't use sum() and average()
        //then we can directly use sum() and average() on the IntStream or DoubleStream or LongStream
        //For IntStream :-
        //IntStream.sum() -> return int
        //IntSream.average() -> return OptionalDouble -> it as Class we can get the value in double using getAsDouble()
        //For DoubleStream :-
        //DoubleStream.sum() -> return double
        //DoubleStream.average() -> return OptionalDouble
        //For LongStream :-
        //LongStream.sum() -> return long
        //LongStream.average() -> return OptionalDouble
        //For getting IntStream using array
        int[] lq = {1,1,1,2,2,3,4,5,6,44};
        int sum = Arrays.stream(lq).sum();
        OptionalDouble avg = Arrays.stream(lq).average();
        System.out.println(sum);
        System.out.println(avg.getAsDouble());

        //To use sum() and average() on Stream class we have to mapToInt or mapToDouble or mapToLong then we can use it
        int w = Stream.of(1,1,1,2,2,3,4,5,6,44).mapToInt(s->s).sum();
        OptionalDouble W = Stream.of(1,1,1,2,2,3,4,5,6,44).mapToLong(s->s).average();

        Stream.of("Hi", "Manish", "Nagarkar", "Mayur").mapToInt(String::length).sum();
        Stream.of("Hi", "Manish", "Nagarkar", "Mayur").mapToInt(String::length).average();

        //Now Collectors topic is over
        //Finding max and min ->
        //If we have Stream class then we have to send Comparator as param to find max
        //Stream.max(Comparator) and Stream.min(Comparator) return Optional<T>
        Optional<Integer> oiMax = Stream.of(1,1,1,2,2,3,4,5,6,44).max(Comparator.naturalOrder());
        Optional<Integer> oiMin = Stream.of(1,1,1,2,2,3,4,5,6,44).min(Comparator.naturalOrder());
        //It return String
        Optional<String> sMax = Stream.of("Hi", "Manish", "Nagarkar", "Mayur").max((a1, b)->a1.length()-b.length());
        System.out.println(sMax.get());

        //But if we convert the Stream into IntStream or or DoubleStream or LongStream
        // using  mapToInt or mapToDouble or mapToLong then we can use max() and min with no Comparator
        //here it return OptionalInt
        OptionalInt oiMax1 = Stream.of(1,1,1,2,2,3,4,5,6,44).mapToInt(s->s).max();
        OptionalInt oiMax2 = Stream.of("Hi", "Manish", "Nagarkar", "Mayur").mapToInt(String::length).max();


        //forEach(Consumer()) -> return nothing  -> Consumer take value and return void
        Stream.of(1,1,1,2,2,3,4,5,6,44).forEach(System.out::println);

        //findFirst() -> it return first element from stream
        //return Optional<T>
        Optional<Integer> first = Stream.of(1,1,1,2,2,3,4,5,6,44).findFirst();
        System.out.println(first);
        Optional<String> firstString = Stream.of("Hi", "Manish", "Nagarkar", "Mayur").findFirst();
        System.out.println(firstString);

        //below are the Intermediate operator

        //1. limit() -> it limit the stream to the value placed
        //for below max size now is 5 -> so {1,1,1,2,2} this value will only present in the stream
        Stream.of(1,1,1,2,2,3,4,5,6,44).limit(5).forEach(System.out::print);
        //stream get cut to {1,1,1}
        Stream.of(1,1,1,2,2,3,4,5,6,44).limit(3).forEach(System.out::print);

        //2. skip() ???


        String strrr = "{{CURRENT_VALUE:2.9}{TARGET_VALUE:2.9}{TARGET_VALUE_X:1537.5,TARGET_VALUE_Y:661.0}" +
                "{UPPER_LIMIT:3.3}{UPPER_LIMIT_X:1410.0,UPPER_LIMIT_Y:589.5}{LOWER_LIMIT:1.0}{LOWER_LIMIT_X:1410.0,LOWER_LIMIT_Y:938.5}}" +
                "{UPPER_CAPTURE_POINT:0.0}{UPPER_CAPTURE_POINT_X:-1.0,UPPER_CAPTURE_POINT_Y:-1.0}" +
                "{LOWER_CAPTURE_POINT:0.0}{LOWER_CAPTURE_POINT_X:-1.0,LOWER_CAPTURE_POINT_Y:-1.0}y" +
                "{WARNING_AREA:25.5}{UPPER_RESTRICTED_AREA:6.0}{LOWER_RESTRICTED_AREA:0.0}" +
                "{SLIDER:0.0}{UNIT_LABEL:mA}{SLIDER_HEIGHT:783.0}}";

        strrr = strrr.substring(2,strrr.length() -2);
        System.out.println(strrr);

        Map<String,String> maped = Arrays.stream(strrr.split("\\}\\{")).map(s->s.split(",")).flatMap(s->Arrays.stream(s)).map(s->s.split(":",2)).collect(Collectors.toMap(i->i[0],i->i[1]));

        System.out.println(maped);





    }
}
