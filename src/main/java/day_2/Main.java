package day_2;


import utilities.InputConverter;

public class Main {
    void main(){
        new Solution().getDistanceValue(InputConverter.getInputList("src/main/resources/day_2/input.txt").getFirst());
        new Solution().getDistanceValueWithRearrange(InputConverter.getInputList("src/main/resources/day_2/input.txt").getFirst());
    }
}
