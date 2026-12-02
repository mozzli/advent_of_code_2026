package day_1;

import utilities.InputConverter;

public class Main {
    void main() {
        new Solution().getMostCommonIds(InputConverter.getInputList("src/main/resources/day_1/input.txt"));
        new Solution().getLeastCommonIds(InputConverter.getInputList("src/main/resources/day_1/input.txt"));
    }
}
