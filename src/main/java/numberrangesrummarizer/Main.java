package numberrangesrummarizer;

import java.util.Collection;

public class Main {
    public static void main(String[] args) {

        NumberRangerImplementation summarizer = new NumberRangerImplementation();

        // for running dummy tests
        String input = "1,3,5,5,7,10,5";

        Collection<Integer> numbers = summarizer.collect(input);
        System.out.println("Collected: " + numbers);


        String summarized = summarizer.summarizeCollection(numbers);
        System.out.println("Summarized: " + summarized);
    }
}
