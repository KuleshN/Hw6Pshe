package taskTreeSet;

import java.util.TreeSet;

public class FindFrontier {

    public int setHigher(TreeSet<Integer> set, int number){
    return set.higher(number);
}
    public int setLower(TreeSet<Integer> set, int number){
        return set.lower(number);
    }
}
