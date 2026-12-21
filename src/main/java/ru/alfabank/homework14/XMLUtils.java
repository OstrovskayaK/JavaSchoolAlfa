package ru.alfabank.homework14;

public class XMLUtils {



public static String createEmptyElement(String tagName) {
    if (tagName == null || tagName.isEmpty()){
        return "<invalid/>";
    }
//    return "<%s><%s>".formatted(tagName, tagName);
    return "<" + tagName + "></" + tagName + ">";
}

}
