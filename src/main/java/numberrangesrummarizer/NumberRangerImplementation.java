package numberrangesrummarizer;

import java.util.*;

public class NumberRangerImplementation implements NumberRangeSummarizer {

    @Override
    public Collection<Integer> collect(String input) {

        // Assumption: there are no non-numeric inputs like letters or any other input

        // handling empty string or null input
        if (input == null || input.trim().isEmpty()) {
            return new ArrayList<>();
        }

        List<Integer> result = new ArrayList<>();
        String[] numArray = input.split(",");
        Arrays.stream(numArray)   // converting to stream for easy processing
               .map(n -> n.trim()) // removing whitespace
                .filter(n -> !n.isEmpty())  // removing empty strings if there are any
                .map(n -> Integer.parseInt(n))  // converting to integer
                .sorted()
                .forEach(x -> result.add(x));

        return result;
    }

    @Override
    public String summarizeCollection(Collection<Integer> input) {

        if (input == null || input.isEmpty()) {
            return "";
        }

        List<String> ans = new ArrayList<>();
        List<Integer> sortedList = new ArrayList<>(input);
        // sorting, in case, input is still not sorted
        Collections.sort(sortedList);
        int i = 0;
        while (i < sortedList.size()) {

            int start = sortedList.get(i);

            // checking for sequential numbers
            while (i < sortedList.size()-1 && (sortedList.get(i)+1 == sortedList.get(i+1))) {
                i = i + 1;
            }

            // non-sequential : sequential
            ans.add(start == sortedList.get(i) ? String.valueOf(start) : String.valueOf(start) + "-" + String.valueOf(sortedList.get(i)));

            i = i + 1;

        }
        return String.join(",", ans);
    }

}
