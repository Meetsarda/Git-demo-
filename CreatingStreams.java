package demos;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Arrays;
import java.util.List;
import java.util.OptionalInt;
import java.util.function.Supplier;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class CreatingStreams {

	public static void main(String[] args) throws Exception {
		
		//from collections - set, map
		 List<Integer> nums = List.of(45,12,67,21,90);  //unmodifiable list
		 //nums.add(23);
		 Stream<Integer> stream= nums.stream();
		 //stream.forEach(n -> System.out.println(n));
		 
		  stream= nums.stream();
		  //System.out.println("count : "+ stream.count());
		 //System.out.println(stream);
		  
		  //from arrays
		  Integer [] arr = {23, 78, 21,54 ,90};
		  Stream<Integer> stream1 = Arrays.stream(arr);
		  //stream1.forEach(n -> System.out.println(n));
		  
		  int [] arr1 = {3,8,9,1,3,5};
		  IntStream obj = Arrays.stream(arr1);
		  //min, max, sum, average - directly		  

		  //using Stream.of function
		  Stream<String> words = Stream.of("one","two","four","five","seven");
		  //words.forEach(System.out::println);    //method reference
		  
		  //Stream.iterate function - no readymade data
		  //Stream.iterate(1, n -> n+1).limit(10).forEach(System.out::println);
		  
		  //Stream.generate function - generate based on specification
		  /*Stream<Double> doubles = Stream.generate(new Supplier<Double>() {
			public Double get() {
				return (double)(Math.round( Math.random() * 100));
			}		  
		  }).limit(5); */
		  Stream<Double> doubles = Stream.generate(
				() ->  (double)(Math.round( Math.random() * 100))).limit(5);			  
		  //doubles.forEach(System.out::println);
		  
		  BufferedReader br = new BufferedReader(new FileReader("D:/myfiles/buffer.txt"));
		  Stream<String> lines = br.lines();
		  lines.forEach(System.out::println);
		  
		  //primitive streams
		  IntStream intstream = IntStream.range(1, 10);
		  OptionalInt intval = intstream.min();
		  if(intval.isPresent())
			  System.out.println(intval.getAsInt());
		  
		  //System.out.println("Min : "+intstream.min().getAsInt());
		  //System.out.println("Max : "+intstream.max().getAsInt());
		  //System.out.println("Sum : "+intstream.sum());
		  //System.out.println("Average : "+intstream.average().getAsDouble());
		  
		  
		  IntStream chars = "coccacola".chars();   //characters
		  chars.forEach(System.out::println);
		  
	}

}
