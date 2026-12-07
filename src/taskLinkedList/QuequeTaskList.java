package taskLinkedList;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
// 2 ое задание
public class QuequeTaskList {
    private Queue<String> queList = new LinkedList<>();

    public void addTaskList(String elem){
        this.queList.offer(elem);
    }
    public LinkedList<String> getQueList(){
        return new LinkedList<>(queList);
    }
    public void printQueList(){
        System.out.println(getQueList());
    }

    public void readAndMadeQueTask(){
        while (!getQueList().isEmpty()){
            String taska = queList.poll();
            System.out.println("Выполнена следующая задача:" + taska);
        }
        System.out.println("Все задачи из очереди выполенны");
    }
 }
