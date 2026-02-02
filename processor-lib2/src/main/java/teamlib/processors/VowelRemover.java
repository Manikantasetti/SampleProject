package teamlib.processors;

import teamlib.base.IProcessor;

public class VowelRemover implements IProcessor {
    @Override
    public String process(String input) {
        if (input == null) return "";
        return input.replaceAll("(?i)[aeiou]", "");
    }
}