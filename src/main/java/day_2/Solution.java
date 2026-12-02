package day_2;

import java.util.List;
import java.util.Map;

public class Solution {

    List<Character> colors = "roygbvroygbv".chars()
            .mapToObj(c -> (char) c)
            .toList();

    public void getDistanceValue(String input){

        List<Character> chars = input.chars().mapToObj(c -> (char) c).toList();
        System.out.println("Robot travels distance of: " + getDistance(chars));
    }

    public void getDistanceValueWithRearrange(String input){
        Map<Character, Integer> colorRank = Map.of(
                'r',6,
                'v',5,
                'b',4,
                'g', 3,
                'y',2,
                'o',1);

        List<Character> chars = input.chars()
                .mapToObj(c -> (char) c).sorted((a, b) -> Integer.compare(colorRank.get(b), colorRank.get(a))).toList();

        System.out.println("Robot, using rearranged list, travels distance of: " + getDistance(chars));
    }

    private int getDistance(List<Character> chars){

        char currentColor = 'r';
        int distance = 0;

        for (Character character: chars){
            distance = distance + getDistance(currentColor, character);
            currentColor = character;
        }

        return distance;
    }

    private int getDistance(char startingPoint, char endingPoint){
        int endingIndex = colors.indexOf(startingPoint) >= colors.indexOf(endingPoint) ? colors.lastIndexOf(endingPoint) : colors.indexOf(endingPoint);
        return endingIndex - colors.indexOf(startingPoint);
    }
}
