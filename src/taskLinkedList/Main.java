package taskLinkedList;

public class Main {
    static void main() {
     Task1List containerList = new Task1List();

     containerList.addStringInList("First String");
     containerList.addStringInList("Second String");
     containerList.addStringInList("Third String");
     containerList.addStringInList("Forth String");


     containerList.printList();

     QuequeTaskList taskaList = new QuequeTaskList();

     taskaList.addTaskList("Задача 1");
     taskaList.addTaskList("Задача 2");
     taskaList.addTaskList("Задача 3");

     taskaList.printQueList();
     taskaList.readAndMadeQueTask();
     taskaList.printQueList();

     // взят первый список задача 3
        containerList.printFirstAndLastElem();


    }
}
