package taskArrayDeque;

import java.util.ArrayDeque;

public class CreateArryDeq {
    private ArrayDeque<Integer> newArrayDeq = new ArrayDeque<>();

    public void setNewArrayDeq(int number){
        this.newArrayDeq.add(number);
    }



    public void printInfo(){
        for( int item : newArrayDeq){
            System.out.println(item);
        }
    }
// дз2
    public void specialset(int numbers){
        newArrayDeq.push(numbers);
    }
    public void specislLIFO(){
        while (!newArrayDeq.isEmpty()){
            System.out.println(newArrayDeq.poll());
        }
    }
}
