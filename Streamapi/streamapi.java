package Streamapi;
/*import java.util.*;
public class streamapi {
public static void main(String[] agrs) {
	List<Integer>number= Arrays.asList(10,20,30,40,50);
	number.stream()
	.filter(n-> n >25)
	.forEach(System.out::println);
}
}*/
/*import java.util.*;
import java.util.stream.Collectors;
public class streamapi {
	public static void  main(String[] args){
		List<Integer> number=Arrays.asList(10,20,30,40,45);
		String result=number.stream()
				.filter(n->n >25)
				.map(String::valueOf)
				.collect(Collectors.joining(" "));
				System.out.println(result);
	}
}*/
/*import java.util.stream.*;
public class streamapi {
	public static void main(String[] args) {
		Stream<String> s=Stream.of("java","react","flutter");
		s.forEach(System.out::println);
	}
}*/
/*import java.util.stream.*;
public class streamapi {
	public static void main(String[] args) {
		Stream.generate(()->"java")
		.limit(5)
		.forEach(System.out::
			println);
	}
}*/
/*import java.util.stream.*;
public class streamapi {
	public static void main(String[] args) {
		Stream.iterate(1,n->n+1)
		.limit(100)
		.forEach(System.out::println);
	}
}*/
/*import java.util.stream.*;
import java.util.*;
public class streamapi {
	public static void main(String[]rgs) {
		List<Integer> numbers=Arrays.asList(10,15,20,30,25,40,55);
		numbers.stream().filter(n -> n%2 == 0)
		.forEach(System.out::println);
	}
}*/
/*import java.util.*;
public class streamapi {
	public static void main(String[] args) {
		List<String> names=Arrays.asList("java","python","spring");
		names.stream()
		.map(String::toUpperCase)
		.forEach(System.out::println);
	}
}*/
/*import java.util.*;
public class streamapi {
	public static void main(String[] args) {
		List<Integer> number=Arrays.asList(9,1,4,5,7,8,3,5);
		number.stream()
		.sorted()
		.forEach(System.out::println);
		System.out.println("\n");
		number.stream()
		.sorted(Comparator.reverseOrder())
		.forEach(System.out::println);
	}
}*/
import java.util.*;
public class streamapi {
public static void main(String[] args) {
	List<Integer> number = Arrays.asList(10,20,10,30,20,40);
	number.stream()
	.distinct()
	.forEach(System.out::println);
}
}
