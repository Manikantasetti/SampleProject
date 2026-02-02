package teamlib.processors;

import teamlib.base.IProcessor;

import java.util.LinkedHashMap;
import java.util.Map;

public class CharacterFrequency implements IProcessor {
    @Override
    public String process(String input) {
        if (input == null) return "";

        Map<Character, Integer> map = new LinkedHashMap<>();
        for (char c : input.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        return map.entrySet()
                .stream()
                .map(e -> e.getKey() + ":" + e.getValue())
                .reduce((a, b) -> a + "," + b)
                .orElse("");
    }
}