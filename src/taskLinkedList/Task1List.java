package taskLinkedList;

import java.util.LinkedList;
// 1 первое задание
public class Task1List {
    private LinkedList<String> stringerList = new LinkedList<>();

    public void addStringInList(String elem){
        this.stringerList.add(elem);
    }
    public LinkedList<String> getStringerList(){
        return new LinkedList<>(stringerList);
    }
    public void printList(){
        System.out.println(getStringerList());
    }
    public void printFirstAndLastElem(){
        System.out.println(stringerList.getFirst() + ":" + stringerList.getLast());
    }
}
