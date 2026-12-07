package taskHashSet;

import java.util.HashSet;

public class Task1HashSet {
    private HashSet<Integer> taskHasSet = new HashSet<>();

    public void setTaskHasSet(int num) {
        this.taskHasSet.add(num);
    }
    public HashSet<Integer> getTaskHasSet(){
        return new HashSet<>(taskHasSet);
    }
    public void printInfo(){
        System.out.println(getTaskHasSet());
    }

}
