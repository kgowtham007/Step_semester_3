package string.class_problems;

public class WordLengthFinder {
    public static String[] findShortestAndLongestWord(String text) {
        String[] words = text.split("\\s+");
        if (words.length == 0) return new String[]{"", ""};

        String shortest = words[0];
        String longest = words[0];

        for (String word : words) {
            String cleanWord = word.replaceAll("[^a-zA-Z]", "");
            if (cleanWord.isEmpty()) continue;
            if (cleanWord.length() < shortest.length()) shortest = cleanWord;
            if (cleanWord.length() > longest.length()) longest = cleanWord;
        }
        return new String[]{shortest, longest};
    }

    public static void main(String[] args) {
        String sentence = "Java is an object oriented programming language";
        String[] result = findShortestAndLongestWord(sentence);
        System.out.println("Shortest: \"" + result[0] + "\" (" + result[0].length() + 
                           ") | Longest: \"" + result[1] + "\" (" + result[1].length() + ")");
    }
}