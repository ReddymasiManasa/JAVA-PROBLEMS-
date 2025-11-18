package DAY4.CollectionsAndFrameWorks;

import java.util.HashMap;
import java.util.Scanner;

public class WordOccurences {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Sentence");
        String input = sc.nextLine();
        sc.nextLine();
        input = input.toLowerCase();
        //Eleminate the punctuation
        input = input.replaceAll("[^a-z]", " ");
        String[] words = input.trim().split("\\s+");

        HashMap<String,Integer> map = new HashMap<>();
        for(String word: words){
            map.put(word, map.getOrDefault(word, 0)+1);
        }  
       System.out.println("Word Occurences");
       for(String i:map.keySet()){
        System.out.println(i+ ": " + map.get(i));
       }
    }
}
