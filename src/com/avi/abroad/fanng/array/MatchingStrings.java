package com.avi.abroad.fanng.array;

/*
 * Interview Pattern: Frequency Count Pattern
 *
 * This problem teaches the Frequency Count Pattern, which is extremely common in interviews.
 *
 * Whenever you see questions like:
 * - Count occurrences
 * - Most frequent element
 * - Duplicate detection
 * - Character frequency
 * - Word frequency
 * - Query frequency
 */

//HackerRank Question link - https://www.hackerrank.com/challenges/sparse-arrays/problem?isFullScreen=true


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MatchingStrings {
    public static void main(String[] args) {
        List<String> stringList = List.of("aba", "baba", "aba", "xzxb");
        List<String> queries = List.of("aba", "xzxb", "ab");
        List<Integer> result = matchingString(stringList, queries);
        System.out.println(result);
    }

    public static List<Integer> matchingString(List<String> stringList, List<String> queries) {
        List<Integer> result = new ArrayList<>();
        Map<String, Integer> freqStrings = new HashMap<>();
        for (String str : stringList) {
            freqStrings.put(str, freqStrings.getOrDefault(str, 0) + 1);

        }

        for (String str : queries) {
            result.add(freqStrings.getOrDefault(str, 0));
        }
        return result;
    }

}