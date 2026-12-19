package gr.aueb.cf.codingfactoryextraexercises.ch17.ReadLinkedList;

import java.util.*;


public class ReadingString {
    public static void main(String[] args) {

        List<Character> name = new ArrayList<>(List.of('b', 'a', 'n', 'a', 'n', 'a'));

        Map<Character, Integer> count = new TreeMap<>();

        for (Character n : name) {
            count.put(n, count.getOrDefault(n, 0)+1);

    }
        System.out.println(count);

//    public void howManyTimes (List<Character> name){
//        List<Character> hasAppeard = new ArrayList<>();
//        for (Character n : name) {
//            hasAppeard.add(n);
//            if (h)
//            new HashMap<>()
//        }
        int total = name.size();

        for(Map.Entry<Character, Integer> e : count.entrySet()) {
            double percent = e.getValue() * 100 / total;
            System.out.println(e.getKey()+"-> "+ e.getValue()+" ("+percent+")");
        }

        count.entrySet().stream().sorted(
                (a, b)
                        -> Integer.compare(b.getValue(),a.getValue())).forEach(
                                (e -> System.out.println(e.getKey() + " -> " + e.getValue())));

    }
}
