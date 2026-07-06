package com.jdevrohany.oneyeardsa.week1;

import java.util.*;

public class GroupAnagram {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> groups = new HashMap<>();

        for(String str : strs){
            //first convert the string to array form
            char[] arr = str.toCharArray();
            Arrays.sort(arr);
            //now convert the array back to string format
            String s = String.copyValueOf(arr);

            //now check the key is present or not
            if(groups.containsKey(s)){
                List<String> getList = groups.get(s);
                getList.add(str);
                groups.put(s, getList);
            }else {
                groups.put(s, new ArrayList<>());
                List<String> getList = groups.get(s);
                getList.add(str);
                groups.put(s, getList);
            }
        }
        //now iterate through hashmap and add it to ans
        List<List<String>> ans = new ArrayList<>();
        for(List<String> listOfString : groups.values()){
            ans.add(listOfString);
        }
        return ans;
    }
}
