package ru.alfabank.homework.homework14;

import org.junit.jupiter.api.Test;
import ru.alfabank.homework14.XMLUtils;

import static org.junit.jupiter.api.Assertions.*;

class XMLUtilsTest {

    @Test
    void createEmptyElement() {
        String tagName = "user";
        String result = "<user></user>";

        String resultTest = XMLUtils.createEmptyElement(tagName);
        assertEquals(result, resultTest, "Empty element created");
    }

    @Test
    void returnNullResult() {
        String tagName = null;
        String result = "<invalid/>";

        String resultTest = XMLUtils.createEmptyElement(tagName);
        assertEquals(result, resultTest, "Element value is null");
    }

    @Test
    void returnEmptyString() {
        String tagName = "";
        String result = "<invalid/>";

        String resultTest = XMLUtils.createEmptyElement(tagName);
        assertEquals(result, resultTest, "Element value is empty");
    }

}