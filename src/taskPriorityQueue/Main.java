package taskPriorityQueue;

public class Main {
    static void main() {
     CreatePriorityQue someQue = new CreatePriorityQue();
     someQue.setNewQue(50);
        someQue.setNewQue(40);
        someQue.setNewQue(30);
        someQue.setNewQue(20);
        someQue.setNewQue(60);

        someQue.printAndDeleteInfo();
    }
}
