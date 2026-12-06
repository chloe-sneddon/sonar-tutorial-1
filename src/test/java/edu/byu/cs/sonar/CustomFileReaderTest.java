package edu.byu.cs.sonar;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;

import static org.junit.jupiter.api.Assertions.*;

class CustomFileReaderTest {

    private CustomFileReader sut;

    @BeforeEach
    void setUp() {
        sut = new CustomFileReader("readMe1.txt");
    }

    @Test
    void testHowManyWordsInFile() throws FileNotFoundException {
        assertEquals(4, sut.howManyWordsInFile(), "There should be 4 words in readMe1.txt");
    }

    @Test
    void testReturnThatWord () throws FileNotFoundException{
        assertEquals("I", sut.returnThatWord(1), "The first word should be I in readMe1.txt");
    }

    @Test
    void testFindNewWord() throws FileNotFoundException{
        sut.findNewWord("C");
        assertEquals("Computer ", sut.getNewSentence(), "Computer should be found when C queried");
    }

    @Test
    void testGetNewSentence() {
        assertEquals("", sut.getNewSentence(), "New sentence should be empty initially");
    }

    @Test
    void setNewSentence() {
        String betterSentence = "New Sentence.";
        sut.setNewSentence(betterSentence);
        assertEquals(betterSentence, sut.getNewSentence());
    }

  @Test
  void testToStringIncludesSentenceAndCount() throws FileNotFoundException {
    sut.howManyWordsInFile(); // count becomes 4
    sut.setNewSentence("Hi");
    assertEquals("Hi 4", sut.toString());
  }

  @Test
  void testEquals() {
    CustomFileReader same = new CustomFileReader("readMe1.txt");
    CustomFileReader different = new CustomFileReader("readMe2.txt");
    assertEquals(sut, same);
    assertNotEquals(sut, different);
    assertNotEquals("not a reader", sut);
  }

  @Test
  void testMissingFileThrows() {
    CustomFileReader missing = new CustomFileReader("does-not-exist.txt");
    assertThrows(FileNotFoundException.class, missing::howManyWordsInFile);
  }
}