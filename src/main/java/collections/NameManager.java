package collections;

import java.util.*;

public class NameManager {

    private List<String> names = new ArrayList<>();

    public void addName(String name) {
        if (name != null) {
            names.add(name);
        }
    }

    public List<String> getNames() {
        return Collections.unmodifiableList(names);
    }

    public void printNames() {
        System.out.println("\nNames List is as follows : \n--------------------------\n");
        for (String name : names) {
            System.out.println(name);
        }
    }

    public void removeLongNames() {
        Iterator<String> iter = names.iterator();
        while (iter.hasNext()) {
            if (iter.next().length() > 15) {
                iter.remove();
            }
        }
    }
}
