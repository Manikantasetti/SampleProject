package teamlib.processors;

import teamlib.base.IProcessor;

public class StringReverser implements IProcessor {
    @Override
    public String process(String input) {
        if (input == null || input.isEmpty()) return "";
        return new StringBuilder(input).reverse().toString();
    }
}