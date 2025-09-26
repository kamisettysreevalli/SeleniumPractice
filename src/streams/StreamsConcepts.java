package streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.testng.annotations.Test;

public class StreamsConcepts {

	@Test
	public void regular() {
		ArrayList<String> names = new ArrayList<>();
		names.add("Sreevalli");
		names.add("Nirmala");
		names.add("Sreevani");
		names.add("Sreeja");
		int count = 0;
		for (int i = 0; i < names.size(); i++) {
			String actual = names.get(i);
			if (actual.startsWith("S")) {
				count++;
			}
		}
		System.out.println(count);
	}

	@Test
	public void stream() {
		ArrayList<String> names = new ArrayList<>();
		names.add("Sreevalli");
		names.add("Nirmala");
		names.add("Sreevani");
		names.add("Sreeja");

		/*
		 * There is no life for intermediate operation if there is no termianl operation
		 * terminal operation will execute only if intermediate operation returns true
		 * For that, first create stream and apply filter as intermediate operation and
		 * ends with terminal operation
		 */
		Long c = names.stream().filter(s -> s.startsWith("S")).count();
		System.out.println(c);

		Long cd = Stream.of("Abhishek", "Amaresh", "Sreevalli", "Amrutha").filter(s -> {
			s.startsWith("A");
			return true;

		}).count();
		System.out.println(cd);

		// print all the names of arraylist
		names.stream().filter(s -> s.length() > 4).forEach(s -> System.out.println(s));

		// get only 1 name from array list
		names.stream().filter(s -> s.length() > 4).limit(1).forEach(s -> System.out.println(s));

	}

	@Test
	public void streamMap() {
		ArrayList<String> names = new ArrayList<>();
		names.add("Sreevalli");
		names.add("Seetha");
		names.add("Sreevani");
		names.add("Sreeja");

		// print all the names ends with "A" in upper case
		// map is used to manipulate the data like uppercase, lowercase ---etc
		Stream.of("Amrutha", "Nirmala", "Teja", "Valli", "Vani").filter(s -> s.endsWith("a")).map(s -> s.toUpperCase())
				.forEach(s -> System.out.println(s));

		// print names which have first letter as "V" with uppercase and sorted
		List<String> names1 = Arrays.asList("Amrutha", "Nirmala", "Teja", "Valli", "Vani", "Vagdevi");
		names1.stream().filter(s -> s.startsWith("V")).sorted().map(s -> s.toUpperCase())
				.forEach(s -> System.out.println(s));

		// concat two streams and check the given name is exists or not with boolean value
		Stream<String> newstream = Stream.concat(names.stream(), names1.stream());
		boolean flag = newstream.anyMatch(s -> s.equalsIgnoreCase("Teja"));
		System.out.println(flag);
	}
	@Test
	public void streamcollect()
	{
		//collect is used to collect the data and stored in List, Map and Set
		List<String> conames = Stream.of("Amrutha", "Nirmala", "Teja", "Valli", "Vani").filter(s -> s.endsWith("a")).map(s -> s.toUpperCase())
		.collect(Collectors.toList());
		System.out.println(conames.get(1));
		
		//print the unique number from the array and sorted
		
		List<Integer> values = Arrays.asList(3,2,9,8,1,4,5,7,6);
		values.stream().distinct().sorted().forEach(s->System.out.println(s));
	}
}
