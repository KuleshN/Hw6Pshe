package taskPriorityQueue;

import java.util.PriorityQueue;

public class CreatePriorityQue {
    private PriorityQueue<Integer> newQue = new PriorityQueue<>();

    public void setNewQue(Integer numb){
        this.newQue.add(numb);
    }

    public PriorityQueue<Integer> getNewQue(){
        return new PriorityQueue<>(newQue);
    }

    public void printAndDeleteInfo(){
        while (!newQue.isEmpty()){
            System.out.println(newQue.poll());
        }
    }


}
