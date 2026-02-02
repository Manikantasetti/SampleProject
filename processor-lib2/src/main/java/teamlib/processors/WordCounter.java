package teamlib.processors;

import teamlib.base.IProcessor;

public class WordCounter implements IProcessor {
    @Override
    public String process(String input) {
        if (input == null) return "0";
        String trimmed = input.trim();
        if (trimmed.isEmpty()) return "0";
        return String.valueOf(trimmed.split("\\s+").length);
    }
}