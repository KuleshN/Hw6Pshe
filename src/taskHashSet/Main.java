package taskHashSet;

public class Main {
    static void main() {
   Task1HashSet fiveHashSet = new Task1HashSet();

        fiveHashSet.setTaskHasSet(5);
        fiveHashSet.setTaskHasSet(4);
        fiveHashSet.setTaskHasSet(3);
        fiveHashSet.setTaskHasSet(2);
        fiveHashSet.setTaskHasSet(1);
        fiveHashSet.setTaskHasSet(1);

        fiveHashSet.printInfo();

   FindNumber someHahSet = new FindNumber();
        System.out.println(someHahSet.tenNumbers);
        someHahSet.findNum(3);
        someHahSet.findNum(32);

   NameHashSet someNames = new NameHashSet();
        System.out.println(someNames.nameHashSet);
        someNames.findName("Саша");
        someNames.findName("Коля");
    }
}
