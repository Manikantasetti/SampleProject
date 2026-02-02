package tests;

import static org.junit.Assert.*;
import org.junit.Test;

import teamlib.processors.*;

public class ProcessorTests {

    @Test
    public void testStringReverser() {
        StringReverser sr = new StringReverser();
        assertEquals("dcba", sr.process("abcd"));
        assertEquals("", sr.process(""));
    }

    @Test
    public void testWordCounter() {
        WordCounter wc = new WordCounter();
        assertEquals("2", wc.process("hello world"));
        assertEquals("0", wc.process(""));
    }

    @Test
    public void testPalindromeChecker() {
        PalindromeChecker pc = new PalindromeChecker();
        assertEquals("true", pc.process("Racecar"));
        assertEquals("false", pc.process("Test"));
    }

    @Test
    public void testVowelRemover() {
        VowelRemover vr = new VowelRemover();
        assertEquals("Hll Wrld", vr.process("Hello World"));
    }

    @Test
    public void testCharacterFrequency() {
        CharacterFrequency cf = new CharacterFrequency();
        assertEquals("a:2,b:1", cf.process("aba"));
    }
}