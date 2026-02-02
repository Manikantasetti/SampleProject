package teamlib.processors;

import teamlib.base.IProcessor;

public class PalindromeChecker implements IProcessor {
    @Override
    public String process(String input) {
        if (input == null || input.isBlank()) return "false";
        String cleaned = input.replaceAll("\\s+", "").toLowerCase();
        return String.valueOf(cleaned.equals(new StringBuilder(cleaned).reverse().toString()));
    }
}