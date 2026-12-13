package taskTreeSet;

import java.util.TreeSet;

public class SetTreeSet {

   private TreeSet<Integer> newTreeSet = new TreeSet<>();

    public void setNewTreeSet(int newTreeSet) {
        this.newTreeSet.add(newTreeSet);
    }

    public TreeSet<Integer> getNewTreeSet(){
        return new TreeSet<>(newTreeSet);
    }

    public void printTreeSet(){
        System.out.println(getNewTreeSet());
    }


}
