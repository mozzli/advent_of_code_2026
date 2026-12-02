package day_1;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class Solution {

    HashMap<String, Integer> idMap = new HashMap<>();

    public void getMostCommonIds(List<String> ids){

        for (String id : ids){
            idMap.put(id, !idMap.containsKey(id) ? 1 : idMap.get(id) + 1);
        }

        List<Entry<String,Integer>> top3Entries = idMap.entrySet().stream()
                .sorted(Entry.<String, Integer>comparingByValue().reversed())
                .limit(3)
                .toList();

        System.out.println("Multiplication of most common ids: " + getIdsMultiplication(top3Entries));
    }

    public void getLeastCommonIds(List<String> ids){

        for (String id : ids){
            idMap.put(id, !idMap.containsKey(id) ? 1 : idMap.get(id) + 1);
        }

        List<Entry<String,Integer>> top3Entries = idMap.entrySet().stream()
                .sorted(Entry.<String, Integer>comparingByValue())
                .limit(3)
                .toList();

        System.out.println("Multiplication of least common ids: " + getIdsMultiplication(top3Entries));
    }

    private Integer getIdsMultiplication(List<Map.Entry<String,Integer>> entries){
       return entries.stream().mapToInt(e -> Integer.parseInt(e.getKey())).reduce(1, (a, b) -> a * b);
    }
}
