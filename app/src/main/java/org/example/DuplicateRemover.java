package org.example;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class DuplicateRemover {

    public <T> ArrayList<T> removeDuplicates(ArrayList<T> list) {
        Set<T> set = new HashSet<>(list);
        return new ArrayList<>(set);
    }
}