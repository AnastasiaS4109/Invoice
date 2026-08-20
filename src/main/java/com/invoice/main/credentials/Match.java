package com.invoice.main.credentials;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Match {
    public static void main(String[] args) {

        String word="fdtrwqfj65";
        String regex="^[a-zA-Z]+$";
        Pattern pattern= Pattern.compile(regex);
        Matcher matcherLetters=pattern.matcher(word);
        System.out.println(matcherLetters.matches());

        String numbers="456789feq";
        String regexN="^[0-9]+$";
        Pattern patternN= Pattern.compile(regexN);
        Matcher matcherNumbers=patternN.matcher(numbers);
        System.out.println(matcherNumbers.matches());

    }
}
